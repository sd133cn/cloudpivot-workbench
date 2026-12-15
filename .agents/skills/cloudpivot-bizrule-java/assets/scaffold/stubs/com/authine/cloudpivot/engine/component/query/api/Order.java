package com.authine.cloudpivot.engine.component.query.api;

/** 排序项（桩）。字段/方向命名与 BizObjectQueryObjectImpl 中实现一致；Dir 枚举值依据常见口径推断。 */
public interface Order {
    String getField();

    Dir getDir();

    enum Dir {
        ASC,
        DESC
    }
}
