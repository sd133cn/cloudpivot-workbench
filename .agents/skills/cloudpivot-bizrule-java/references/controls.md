# 控件类型 → Java 数据结构对照

前提：`Map<String, Object> dataMap = bizObject.getData();`。所有取值先判空再强转；示例里的 `"Xxx1"` 都替换成设计器里的真实控件编码。

## 内置字段

| key | Java 类型 | 说明 |
|---|---|---|
| `id` | `String` | 表单数据 id |
| `workflowInstanceId` | `String` | 流程实例 id |
| `sequenceNo` | `String` | 单据号 |
| `sequenceStatus` | `String` | `DRAFT` 草稿 / `PROCESSING` 进行中 / `COMPLETED` 已完成 / `CANCELED` 已取消 / `EXCEPTION` 流程异常 |
| `creater` | `ArrayList<SelectionValue>` | 创建人（结构同人员控件） |
| `createdTime` | `Timestamp` | 创建时间 |
| `modifier` | `ArrayList<SelectionValue>` | 修改人 |
| `modifiedTime` | `Timestamp` | 修改时间 |

## 基础控件

| 控件 | Java 类型 | 备注 |
|---|---|---|
| 短文本 / 长文本 / 下拉单选 | `String` | |
| 复选框 / 下拉多选 | `String` | 多值分号分隔，如 `"选项2;选项3"`，自行 `split(";")` |
| 日期 | `java.sql.Timestamp` | LocalDateTime 转 Timestamp 见下方助手 |
| 数值 | `java.math.BigDecimal` | 运算全程 BigDecimal，别用 double |
| 逻辑 | `Boolean` | |
| 地址 | `String` | 内容是 JSON：`{"provinceName":"广东省","cityName":"广州市","districtName":"南沙区","address":"...","lng":113.499571,"lat":22.834773,"adcode":"440115",...}`，自行解析 |

```java
String shortText = (String) dataMap.get("ShortText1");
Timestamp date = (Timestamp) dataMap.get("Date1");
BigDecimal number = (BigDecimal) dataMap.get("Amount1");
String checkBox = (String) dataMap.get("CheckBox1"); // "选项2;选项3"
Boolean logic = (Boolean) dataMap.get("Logic1");
String addressJson = (String) dataMap.get("Address1");
```

## 选人控件（人员 / 部门 / 混合选人）

单选多选结构相同，都是 `List<SelectionValue>`；`SelectionValue` 方法：

| 方法 | 返回 | 说明 |
|---|---|---|
| `getId()` | `String` | 人员/部门 ID |
| `getName()` | `String` | 名称 |
| `getFullDepartment()` | `String` | 全路径部门，如 `XX部/XX科/XX系/工程1组` |
| `getDepartmentId()` | `String` | 所属部门 id（部门控件可能没有值，判空） |
| `getType()` | `String` | `"USER"`（人员）/ `"DEPARTMENT"`（部门）；混合选人逐元素区分 |

**不要直接强转后在 for 循环里反复取**（见 SKILL.md 硬规则 5），用助手一次取安全列表：

```java
@SuppressWarnings("unchecked")
private ArrayList<SelectionValue> getSelectionList(Map<String, Object> dataMap, String code) {
    ArrayList<SelectionValue> result = new ArrayList<SelectionValue>();
    Object value = dataMap.get(code);
    if (value instanceof List) {
        for (Object item : (List<Object>) value) {
            if (item instanceof SelectionValue) {
                result.add((SelectionValue) item);
            }
        }
    }
    return result;
}
```

## 附件类控件（附件 / 图片 / 手写签名）

三者结构相同：`List<Map<String, Object>>`，每行 key：

| key | Java 类型 | 备注 |
|---|---|---|
| `name` | `String` | 文件名（签名默认 `signsture.png`） |
| `fileExtension` | `String` | 扩展名（签名默认 null） |
| `id` | `String` | 行 id |
| `refId` | `String` | 文件引用（refId 前缀 + 文件名） |
| `creater` | `ArrayList<SelectionValue>` | 上传人 |
| `createdTime` | `Timestamp` | 上传时间 |
| `fileSize` | `Integer` | 字节。**已知 bug：附件控件读出来恒为 0**；图片正常，签名默认 null |

```java
List<Map<String, Object>> photos = (ArrayList<Map<String, Object>>) dataMap.get("Photo1");
if (photos != null && !photos.isEmpty()) {
    Map<String, Object> photo = photos.get(0);
    String name = (String) photo.get("name");
    String refId = (String) photo.get("refId");
}
```

## 子表

`List<Map<String, Object>>`，每行结构和主表 dataMap 同构（key 是子表内控件编码 + 内置字段）：

| key | Java 类型 | 说明 |
|---|---|---|
| `id` | `String` | 行数据 id |
| `parentId` | `String` | 父表单数据 id |
| `sortKey` | `BigDecimal` | 行排序号，第一行为 1 |
| `rowStatus` | `String` | `Added` / `Modified` / `Deleted` / `Unchange` |

增行 = 新 HashMap put 控件值 + `rowStatus=Added` 后 add 进列表；改行 = put 新值 + `Modified`；删行 = put `Deleted`。三种都要 `engine.updateBizObject(bizObject, false)` 连带保存。遍历行时注意跳过 `Deleted` 行：

```java
for (Map<String, Object> row : sheet) {
    if ("Deleted".equals(row.get("rowStatus"))) continue;
    Object v = row.get("Amount1"); // 依旧先判空
}
```

## 日期助手

```java
private Timestamp convertLocalDateTimeToTimestamp(LocalDateTime localDateTime) {
    Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
    return new Timestamp(instant.toEpochMilli());
}
```
