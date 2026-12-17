package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.api.model.runtime.SelectionValue;
import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 示例业务规则：表单编码 MDLDemoForm + 规则编码 D001 → 类名 [表单编码+业务规则编码]Handler。
 *
 * 业务场景：流程审批完成（sequenceStatus=COMPLETED）时，
 * 查询明细表单 MDLDemoChild 中引用本表单的所有记录，
 * 汇总其数值控件 Amount1，把合计写回本表单数值控件 TotalAmount。
 *
 * 本目录（samples/）只是参考示例，不参与你的规则编写。
 * 业务规则写在 src/<类名>.java（public 类名 = 文件名），就地修改。
 * 校验：在 bizrule-scaffold 目录运行 scripts/check.ps1，javac 退出码 0 即通过。
 */
public class MDLDemoFormD001Handler extends BaseHandler {

    /** 明细表单（子表模型）编码。 */
    private static final String CHILD_SCHEMA = "MDLDemoChild";

    @Override
    @SuppressWarnings("unchecked")
    public Object handle(Request request) {
        BizObject bizObject = request.getData().getBizObject();
        OpenEngine engine = this.getOpenEngine(request);
        Map<String, Object> dataMap = bizObject.getData();

        // 1. 触发条件：只在流程完成后执行（sequenceStatus: DRAFT/PROCESSING/COMPLETED/CANCELED/EXCEPTION）
        if (!"COMPLETED".equals(dataMap.get("sequenceStatus"))) {
            return bizObject;
        }

        // 2. 读主表数据：dataMap 的 key 是控件编码或内置字段，取值先判空、按控件类型强转
        String formId = (String) dataMap.get("id");
        String reason = (String) dataMap.get("ShotText1"); // 短文本控件 → String

        // 3. 选人控件（人员/部门/混合）→ List<SelectionValue>；用安全转换助手，不要在 for 循环里反复查
        ArrayList<SelectionValue> owners = getSelectionList(dataMap, "Member1");
        String ownerName = owners.isEmpty() ? "" : owners.get(0).getName();

        // 4. 跨表单查询：BizObjectQuery 匿名类，覆写 getSchemaCode() + getFilterExpression()
        final String filterValue = (reason == null) ? "" : reason;
        BizObjectQuery query = new BizObjectQuery() {
            @Override
            public String getSchemaCode() {
                return CHILD_SCHEMA;
            }

            @Override
            public FilterExpression getFilterExpression() {
                return new FilterExpression.And(
                        new FilterExpression.Item("RefFormId", FilterExpression.Op.Eq, formId),
                        new FilterExpression.Item("ShotText123", FilterExpression.Op.Eq, filterValue));
            }
        };
        List<BizObject> children = engine.listBizObjects(query);

        // 5. 聚合明细数值：数值控件 → BigDecimal
        BigDecimal total = BigDecimal.ZERO;
        for (BizObject child : children) {
            Object amount = child.getData().get("Amount1");
            if (amount instanceof BigDecimal) {
                total = total.add((BigDecimal) amount);
            }
        }

        // 6. 写回本表单并保存（第二个参数 false = 不触发计算规则）
        dataMap.put("TotalAmount", total);
        if (!ownerName.isEmpty()) {
            dataMap.put("Remark1", "负责人：" + ownerName); // 长文本控件 → String
        }
        engine.updateBizObject(bizObject, false);
        return bizObject;
    }

    /** 选人控件取值助手：dataMap 里可能是 List 或 null，逐元素 instanceof 安全收集。 */
    @SuppressWarnings("unchecked")
    private ArrayList<SelectionValue> getSelectionList(Map<String, Object> dataMap, String code) {
        ArrayList<SelectionValue> result = new ArrayList<SelectionValue>();
        Object value = dataMap.get(code);
        if (value instanceof List) {
            for (Object item : (List<Object>) value) {
                if (item instanceof SelectionValue) {
                    result.add((SelectionValue) item);
                }
            }
        }
        return result;
    }
}
