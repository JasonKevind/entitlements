package com.entitlements.articles.service.Impl.NodeConditionStrategy;

import java.util.List;
import java.util.Map;

import com.entitlements.articles.service.NodeCondition;
import com.entitlements.articles.service.PolicyEngine;

public class AllOfStrategy implements NodeCondition {

    public  boolean evaluate(Object node, Map<String, Object> ctx,Map<?,?> mapNode) {  
            List<Object> conditions = (List<Object>) mapNode.get("allOf");
            return conditions.stream()
                .allMatch(cond -> PolicyEngine.evaluateNode(cond, ctx));
    }
    
}
