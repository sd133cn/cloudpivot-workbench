# 查询：BizObjectQuery + FilterExpression

## 基本形态

匿名子类覆写 `getSchemaCode()`（查哪个表单）+ `getFilterExpression()`（条件）。查询结果的每行还是 `BizObject`，用 `getData()` 读，规则同本表单 dataMap（判空！）。

```java
final String targetValue = someValue; // 匿名类里引用的局部变量必须是 effectively final
BizObjectQuery query = new BizObjectQuery() {
    @Override
    public String getSchemaCode() { return "MDLDemoFormA001"; }
    @Override
    public FilterExpression getFilterExpression() {
        return new FilterExpression.Item("ShotText123", FilterExpression.Op.Eq, targetValue);
    }
};
List<BizObject> list = engine.listBizObjects(query);
if (list != null && !list.isEmpty()) { ... }
```

匿名类内引用的外部变量要 effectively final——从 dataMap 取的动态值先赋给 final 局部变量再进匿名类。

## 组合条件

`And`/`Or` 构造：`(FilterExpression first, FilterExpression second, FilterExpression... rest)` 或 `(List<FilterExpression>)`，可嵌套。列表值匹配用 `Op.In`（value 传 `List`），**不要**往 And/Or 的 varargs 里塞 `List<String>`（官方文档示例里有这种笔误，编译不过）。

```java
FilterExpression a = new FilterExpression.Item("ShotText123", FilterExpression.Op.Eq, "小明");
FilterExpression b = new FilterExpression.Item("LongText123", FilterExpression.Op.Eq, "三班");
return new FilterExpression.And(a, b);

FilterExpression in = new FilterExpression.Item("ShotText123", FilterExpression.Op.In,
        Arrays.asList("小强", "小张"));
return new FilterExpression.Or(a, in);
```

## 操作符全集（FilterExpression.Op）

| Op | 语义 | | Op | 语义 |
|---|---|---|---|---|
| `Eq` | 等于 | | `NotEq` | 不等于 |
| `Like` | 模糊匹配 | | `NotLike` | 不模糊匹配 |
| `LLike` | 左模糊匹配 | | `NotLLike` | 不左模糊匹配 |
| `Gt` | 大于 | | `Lt` | 小于 |
| `Gte` | 大于等于 | | `Lte` | 小于等于 |
| `In` | 在范围内（value=List） | | `NotIn` | 不在范围内 |
| `Reg` | 正则匹配 | | `NotReg` | 不正则匹配 |
| `Between` | 范围内（SAP 风格） | | `NotBetween` | 范围外 |
| `IsNull` | 空值 | | `IsNotNull` | 非空值 |
| `LengthEq` | 长度等于 | | `LengthNotEq` | 长度不等于 |

## 其他查询入口（OpenEngine）

- `engine.countBizObject(query)` → `long`：只要计数时别拉全量列表。
- `engine.getBizObject(schemaCode, id, queryChildCodes)`：按 id 取单条，第三参数传子表编码列表则连带子表（可传 `null`/`Collections.emptyList()`）。

## 分页与排序（未验证，慎用）

`BizObjectQuery` 还可覆写 `getPageable()`（接口 `Pageable`：`getStart()`/`getLimit()`）与 `getSortable()`。桩里有这两个类型可编译通过，但字段/枚举成员未经文档或反编译验证（`Order.Dir` 是猜测值）——写之前先在云枢文档核实，别当成已验证口径。默认 `showTotal()` 在 `BizObjectQuery` 里被定为 `false`。

## 注意

- 循环里不要反复取 `ArrayList<SelectionValue>`（SKILL.md 硬规则 5）。
- 查询结果判空：`list != null && !list.isEmpty()`；每行 `getData()` 里控件同样可能 null。
