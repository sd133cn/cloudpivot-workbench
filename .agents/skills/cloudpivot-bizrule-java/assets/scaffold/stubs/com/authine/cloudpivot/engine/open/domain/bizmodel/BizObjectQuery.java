package com.authine.cloudpivot.engine.open.domain.bizmodel;

import com.authine.cloudpivot.foundation.orm.api.model.BizObjectQueryObject;

/**
 * 业务规则查询入口：用匿名子类实现，至少覆写 getSchemaCode() 与 getFilterExpression()。
 */
public abstract class BizObjectQuery implements BizObjectQueryObject {
    public BizObjectQuery() {
    }

    public final boolean showTotal() {
        return false;
    }
}
