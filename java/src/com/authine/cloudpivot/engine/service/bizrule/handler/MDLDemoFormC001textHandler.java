package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;
import java.util.Map;

public class MDLDemoFormC001textHandler extends BaseHandler {

    @Override
    public Object handle(Request request) {
        // 获取bo
        BizObject bizObject = request.getData().getBizObject();
        // 获取自定义业务规则执行参数
        Map<String, Object> param = request.getData().getCustomParams();
        OpenEngine engine = this.getOpenEngine(request);
        
        // do something
        return bizObject;
    }
}
