package org.json;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * org.json.JSONObject 的最小编译桩（仅供本地校验，非官方实现）。
 * 云枢引擎运行时 classpath 带 org.json（生产业务规则已在用）；本地用本桩校验签名。
 * 只覆盖业务规则常见用法：put / toString / get / opt*。运行时以引擎内置版本为准。
 */
public class JSONObject {

    private final Map<String, Object> map = new LinkedHashMap<>();

    public JSONObject() {
    }

    public JSONObject put(String key, Object value) {
        map.put(key, value);
        return this;
    }

    public Object get(String key) {
        return map.get(key);
    }

    public String getString(String key) {
        Object v = map.get(key);
        return v == null ? null : String.valueOf(v);
    }

    public boolean has(String key) {
        return map.containsKey(key);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> e : map.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(e.getKey()).append("\":\"").append(e.getValue()).append('"');
        }
        return sb.append('}').toString();
    }
}
