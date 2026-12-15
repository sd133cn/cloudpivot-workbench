package com.authine.cloudpivot.engine.service.bizrule.handler;

import com.authine.cloudpivot.engine.open.service.OpenEngine;
import com.authine.cloudpivot.engine.service.bizrule.handler.context.Request;

/**
 * 业务规则 Handler 基类（桩）。
 * 平台下载的规则文件包名为 handler（正确拼写）；历史文档口径为 hander，两者并存，
 * 以平台下载的规则文件为准。getOpenEngine 在桩中返回 null，仅用于本地编译校验。
 */
public abstract class BaseHandler {

    /** 业务规则入口。返回值语义由规则类型决定（表单规则一般 return 本表单 bizObject）。 */
    public abstract Object handle(Request request);

    /** 获取引擎实例。运行时由云枢注入；桩内为编译占位。 */
    protected OpenEngine getOpenEngine(Request request) {
        return null;
    }
}
