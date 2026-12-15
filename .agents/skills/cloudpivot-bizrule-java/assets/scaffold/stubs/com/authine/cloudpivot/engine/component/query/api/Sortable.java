package com.authine.cloudpivot.engine.component.query.api;

import java.util.List;

/** 排序参数（桩，签名与 BizObjectQueryObjectImpl 中实现一致，可用 lambda / 方法引用实现）。 */
public interface Sortable {
    List<? extends Order> getOrders();
}
