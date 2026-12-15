package com.authine.cloudpivot.engine.api.model.runtime;

/**
 * 人员/部门/混合选人控件的值对象。
 * 桩方法集依据云枢业务规则文档中的实际用法整理（getId/getName/getFullDepartment/getDepartmentId/getType）。
 */
public class SelectionValue {
    public static final String USER = "USER";
    public static final String DEPARTMENT = "DEPARTMENT";

    private String id;
    private String name;
    private String fullDepartment;
    private String departmentId;
    private String type;

    public SelectionValue() {
    }

    public SelectionValue(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() { return this.id; }

    public void setId(String id) { this.id = id; }

    public String getName() { return this.name; }

    public void setName(String name) { this.name = name; }

    /** 人员/部门全路径，例如：'XX部/XX科/XX系/工程1组'。 */
    public String getFullDepartment() { return this.fullDepartment; }

    public void setFullDepartment(String fullDepartment) { this.fullDepartment = fullDepartment; }

    public String getDepartmentId() { return this.departmentId; }

    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    /** 控件类型：人员控件 'USER'、部门控件 'DEPARTMENT'、混合选人二者之一。 */
    public String getType() { return this.type; }

    public void setType(String type) { this.type = type; }
}
