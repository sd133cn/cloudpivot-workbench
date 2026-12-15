package com.authine.cloudpivot.foundation.orm.api.model;

import com.authine.cloudpivot.engine.api.model.ModelViewQueryModel;
import com.authine.cloudpivot.engine.component.query.api.DynamicQueryObject;
import com.authine.cloudpivot.engine.component.query.api.FilterExpression;
import com.authine.cloudpivot.engine.component.query.api.Pageable;
import com.authine.cloudpivot.engine.component.query.api.Sortable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 查询对象契约（与云枢运行时反编译类对齐，去掉 guava 依赖）。业务规则里用 BizObjectQuery 匿名类实现。 */
public interface BizObjectQueryObject extends DynamicQueryObject {
    String getSchemaCode();

    default Object getTarget() {
        return "i_" + this.getSchemaCode();
    }

    default FilterExpression getFilterExpression() {
        return FilterExpression.empty;
    }

    default List<String> getDisplayFields() {
        return Collections.emptyList();
    }

    default Pageable getPageable() {
        return null;
    }

    default Sortable getSortable() {
        return Collections::emptyList;
    }

    default List<String> getGroupByFields() {
        return Collections.emptyList();
    }

    default Map<String, Object> getQuotes() {
        return new HashMap<>();
    }

    default QueryRelationObject getQueryRelationObject() {
        return null;
    }

    default ModelViewQueryModel getViewType() {
        return new ModelViewQueryModel();
    }

    default FilterExpression getAuthFilterExpression() {
        return FilterExpression.empty;
    }

    default FilterExpression getFilterExpressionExcludeAuth() {
        return FilterExpression.empty;
    }

    default boolean showParticipant() {
        return false;
    }

    default boolean getChildPageEnable() {
        return false;
    }

    default boolean showTotal() {
        return true;
    }
}
