package com.entitlements.articles.service;

import java.util.Map;

public interface NodeCondition {
    public boolean evaluate(Object node, Map<String, Object> ctx, Map<?,?> mapNode);
    default String resolve(String key, Map<String, Object> ctx) {

        // If key exists in context → attribute
        if (ctx.containsKey(key)) {
            Object val = ctx.get(key);
            return val == null ? null : val.toString();
        }

        // Else treat as literal
        return key;
    }
}
