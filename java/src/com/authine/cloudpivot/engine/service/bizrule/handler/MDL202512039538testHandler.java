package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;
import java.util.Map;




public class MDL202512039538testHandler extends BaseHandler {

    @Override
    public Object handle(Request request) {
        // 获取bo
        BizObject bizObject = request.getData().getBizObject();
        // 获取自定义业务规则执行参数
        Map<String, Object> param = request.getData().getCustomParams();
        // do something
        String version = System.getProperty("java.version");
        String vendor = System.getProperty("java.vendor");
        String home = System.getProperty("java.home");
        String vm_name = System.getProperty("java.vm.name");
        return bizObject;
    }





}
