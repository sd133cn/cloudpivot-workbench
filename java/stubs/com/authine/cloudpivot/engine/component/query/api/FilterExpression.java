package com.authine.cloudpivot.engine.component.query.api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 过滤表达式（与云枢运行时反编译类对齐，去掉 guava 依赖）。
 * 用法：new FilterExpression.Item(字段编码, FilterExpression.Op.Eq, 值)；
 * 组合：new FilterExpression.And(a, b, ...) / new FilterExpression.Or(a, b, ...)。
 */
public interface FilterExpression extends Serializable {

    FilterExpression empty = new FilterExpression() {
        @Override
        public String toString() {
            return "object empty:FilterExpression";
        }
    };

    default boolean isEmpty() {
        return this == empty;
    }

    /** 逻辑"与"。 */
    final class And extends Composite {
        public And(FilterExpression first, FilterExpression second, FilterExpression... rest) {
            super(first, second, rest);
        }

        public And(List<FilterExpression> filterExpressionList) {
            super(filterExpressionList);
        }
    }

    /** 逻辑"或"。 */
    final class Or extends Composite {
        public Or(FilterExpression first, FilterExpression second, FilterExpression... rest) {
            super(first, second, rest);
        }

        public Or(List<FilterExpression> filterExpressionList) {
            super(filterExpressionList);
        }
    }

    abstract static class Composite implements FilterExpression {
        public final List<FilterExpression> items;

        public Composite(FilterExpression first, FilterExpression second, FilterExpression... rest) {
            boolean hasRest = rest != null && rest.length > 0;
            int capacity = 2 + (hasRest ? rest.length : 0);
            List<FilterExpression> its = new ArrayList<>(capacity);
            its.add(first);
            its.add(second);
            if (hasRest) {
                its.addAll(Arrays.asList(rest));
            }
            this.items = its.stream().filter(it -> it != empty).collect(Collectors.toList());
        }

        public Composite(List<FilterExpression> filterExpressionList) {
            if (filterExpressionList.size() < 2) {
                throw new IllegalArgumentException("列表中必须至少包含两个过滤表达式");
            }
            this.items = filterExpressionList.stream().filter(it -> it != empty).collect(Collectors.toList());
        }
    }

    /** 单个过滤条件。 */
    final class Item implements FilterExpression {
        public final String field;
        public final Op op;
        public final Object value;

        public Item(String field, Op op, Object value) {
            this.field = field;
            this.op = op;
            this.value = value;
        }
    }

    enum Op {
        Eq,            // 等于
        Like,          // 模糊匹配
        LLike,         // 左模糊匹配
        Gt,            // 大于
        Lt,            // 小于
        Gte,           // 大于等于
        Lte,           // 小于等于
        In,            // 在范围内（value 传 List）
        Reg,           // 正则匹配
        Between,       // 在范围内（SAP风格）
        IsNull,        // 空值
        NotEq,         // 不等于
        NotIn,         // 不在范围内
        NotLike,       // 不模糊匹配
        NotLLike,      // 不左模糊匹配
        NotReg,        // 不正则匹配
        NotBetween,    // 不在范围内（SAP风格）
        IsNotNull,     // 非空值
        LengthEq,      // 长度等于
        LengthNotEq;   // 长度不等于
    }
}
