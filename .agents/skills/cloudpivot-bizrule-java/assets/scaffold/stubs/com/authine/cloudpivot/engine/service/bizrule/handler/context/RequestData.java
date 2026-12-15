package com.authine.cloudpivot.engine.service.bizrule.handler.context;

import com.authine.cloudpivot.engine.domain.runtime.BizObject;
import java.util.Map;

/**
 * 业务规则入参数据：本表单对象 + 自定义参数。与云枢运行时反编译类对齐（裁剪版）。
 */
public class RequestData {
    private BizObject bizObject;
    private Map<String, Object> customParams;

    public RequestData() {
    }

    public RequestData(BizObject bizObject, Map<String, Object> customParams) {
        this.bizObject = bizObject;
        this.customParams = customParams;
    }

    public BizObject getBizObject() { return this.bizObject; }

    public Map<String, Object> getCustomParams() { return this.customParams; }

    public void setBizObject(final BizObject bizObject) { this.bizObject = bizObject; }

    public void setCustomParams(final Map<String, Object> customParams) { this.customParams = customParams; }
}
