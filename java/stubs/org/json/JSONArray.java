package org.json;

import java.util.ArrayList;
import java.util.List;

/**
 * org.json.JSONArray 的最小编译桩（仅供本地校验，非官方实现）。
 * 运行时以云枢引擎内置版本为准。
 */
public class JSONArray {

    private final List<Object> list = new ArrayList<>();

    public JSONArray() {
    }

    public JSONArray add(Object value) {
        list.add(value);
        return this;
    }

    /** 标准 org.json.JSONArray 的追加方法（put(Object) 追加到末尾）；平台规则文件即用此方法，云枢引擎内置真实实现 */
    public JSONArray put(Object value) {
        list.add(value);
        return this;
    }

    public Object get(int index) {
        return list.get(index);
    }

    public int length() {
        return list.size();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
