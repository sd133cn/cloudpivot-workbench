package com.authine.cloudpivot.engine.service.bizrule.handler.context;

/**
 * 业务规则入口上下文（裁剪版：仅保留业务规则实际使用的 data）。
 */
public class Request {
    private Context context;
    private RequestData data;

    public Request() {
    }

    public Request(RequestData data) {
        this.data = data;
    }

    public RequestData getData() { return this.data; }

    public void setData(final RequestData data) { this.data = data; }

    public Context getContext() { return this.context; }

    public void setContext(final Context context) { this.context = context; }
}
