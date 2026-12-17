package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 业务规则：表单编码 MDLDemoMain + 规则编码 R001 → 类名 [表单编码+业务规则编码]Handler。
 *
 * 业务场景：本表单流程审批完成（sequenceStatus=COMPLETED）时，
 * 查询目标表单 MDLDemoFormB001 中短文本控件 ShotText123 等于本表单 ShotText1 当前值的所有记录，
 * 汇总其数值控件 Amount1（空值跳过），把合计写回本表单数值控件 Amount2 并保存（不触发计算规则）。
 */
public class MDLDemoMainR001Handler extends BaseHandler {

    /** 目标表单编码。 */
    private static final String TARGET_SCHEMA = "MDLDemoFormB001";

    @Override
    public Object handle(Request request) {
        BizObject bizObject = request.getData().getBizObject();
        OpenEngine engine = this.getOpenEngine(request);
        Map<String, Object> dataMap = bizObject.getData();

        // 1. 触发条件：只在流程审批完成后执行
        if (!"COMPLETED".equals(dataMap.get("sequenceStatus"))) {
            return bizObject;
        }

        // 2. 读本表单短文本控件 ShotText1（→ String），先判空：为空无法按等值查询，直接返回
        Object shotValue = dataMap.get("ShotText1");
        if (shotValue == null) {
            return bizObject;
        }
        final String filterValue = (String) shotValue;

        // 3. 跨表单查询：ShotText123 等于本表单 ShotText1 的当前值
        BizObjectQuery query = new BizObjectQuery() {
            @Override
            public String getSchemaCode() {
                return TARGET_SCHEMA;
            }

            @Override
            public FilterExpression getFilterExpression() {
                return new FilterExpression.Item("ShotText123", FilterExpression.Op.Eq, filterValue);
            }
        };
        List<BizObject> list = engine.listBizObjects(query);

        // 4. 聚合数值控件 Amount1（→ BigDecimal），空值跳过
        BigDecimal total = BigDecimal.ZERO;
        if (list != null) {
            for (BizObject item : list) {
                Object amount = item.getData().get("Amount1");
                if (amount instanceof BigDecimal) {
                    total = total.add((BigDecimal) amount);
                }
            }
        }

        // 5. 合计写回本表单数值控件 Amount2 并保存（第二个参数 false = 不触发计算规则）
        dataMap.put("Amount2", total);
        engine.updateBizObject(bizObject, false);
        return bizObject;
    }
}
