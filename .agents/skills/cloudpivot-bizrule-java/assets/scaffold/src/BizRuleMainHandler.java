package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.open.domain.bizmodel.BizObjectQuery;
import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 业务规则主入口（唯一业务规则文件，固定命名，就地修改，不要在 src/ 新建其他 .java）。
 *
 * 交付方式：整个文件内容粘贴到平台业务规则代码框覆盖。因此本文件必须自包含——
 * 辅助方法全部写在本类体内；import 只允许平台 classpath 已有的类
 * （com.authine.* / java.* / javax.* / org.json），引平台没有的模块在平台上无效。
 *
 * 粘回云枢设计器时：按平台口径把类名改成 [表单编码+业务规则编码]Handler
 * （如 MDLDemoFormD001Handler），其余代码原样粘贴。
 *
 * 参考示例见 samples/；校验：pwsh scripts/check.ps1，退出码 0 即通过。
 */
public class BizRuleMainHandler extends BaseHandler {

    @Override
    public Object handle(Request request) {
        BizObject bizObject = request.getData().getBizObject();
        OpenEngine engine = this.getOpenEngine(request);

        // TODO: 业务逻辑写在这里。读 dataMap 先判空再强转；改完数据 engine.updateBizObject(bizObject, false) 保存。

        return bizObject;
    }
}
