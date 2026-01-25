package com.entitlements.articles.service.Impl.NodeConditionStrategy;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import com.entitlements.articles.service.NodeCondition;

public class NeqStrategy implements NodeCondition {

    public boolean evaluate(Object node, Map<String, Object> ctx, Map<?,?> mapNode) {
        // TODO Auto-generated method stub
        List<String> args = (List<String>) mapNode.get("neq");
        return Objects.equals(
                    resolve(args.get(0), ctx),
                    resolve(args.get(1), ctx)
                );
    }
    
}
