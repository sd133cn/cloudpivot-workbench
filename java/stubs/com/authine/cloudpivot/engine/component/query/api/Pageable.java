package com.authine.cloudpivot.engine.component.query.api;

/** 分页参数（桩，签名与 BizObjectQueryObjectImpl 中实现一致）。 */
public interface Pageable {
    int getStart();

    int getLimit();
}
