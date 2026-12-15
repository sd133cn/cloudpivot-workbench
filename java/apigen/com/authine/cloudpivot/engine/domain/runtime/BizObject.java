package com.authine.cloudpivot.engine.domain.runtime;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/**
 * 业务对象（表单数据载体）。与云枢运行时反编译类对齐（裁剪版）。
 */
public class BizObject implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String DATAROWSTATUS = "rowStatus";

    private String id;
    private String schemaCode;
    private Map<String, Object> data;
    private boolean loadedFromDb = false;
    private BizObject oldBizObject;
    private String manualParticipants;
    private String formCode;
    private BizObjectExtendInfo extendInfo;

    public BizObject() {
    }

    public BizObject(String schemaCode, String id, Map<String, Object> data) {
        this.schemaCode = schemaCode;
        this.id = id;
        this.data = data;
    }

    public BizObject(String schemaCode, String id, Map<String, Object> data, BizObject oldBizObject) {
        this.schemaCode = schemaCode;
        this.id = id;
        this.data = data;
        this.oldBizObject = oldBizObject;
    }

    public void assign(String id, String schemaCode, Map<String, Object> data) {
        this.id = id;
        this.schemaCode = schemaCode;
        this.data = data;
    }

    public String getId() { return this.id; }

    public void setObjectId(String id) { this.id = id; }

    public String getSchemaCode() { return this.schemaCode; }

    public Map<String, Object> getData() {
        return this.data == null ? Collections.emptyMap() : this.data;
    }

    public BizObject getOldBizObject() { return this.oldBizObject; }

    public void setOldBizObject(BizObject oldBizObject) { this.oldBizObject = oldBizObject; }

    public boolean isLoadedFromDb() { return this.loadedFromDb; }

    public void setLoadedFromDb(boolean loadedFromDb) { this.loadedFromDb = loadedFromDb; }

    public String getManualParticipants() { return this.manualParticipants; }

    public void setManualParticipants(String manualParticipants) { this.manualParticipants = manualParticipants; }

    public String getFormCode() { return this.formCode; }

    public void setFormCode(String formCode) { this.formCode = formCode; }

    public BizObjectExtendInfo getExtendInfo() { return this.extendInfo; }

    public void setExtendInfo(BizObjectExtendInfo extendInfo) { this.extendInfo = extendInfo; }
}
