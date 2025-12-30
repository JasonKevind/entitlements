package com.entitlements.articles.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class PolicyEngine {

    /**
     * Entry point
     */
    public boolean evaluate(Map<String, Object> policy, Map<String, Object> context) {
        return evaluateNode(policy, context);
    }
//     Map.of(
//     "user.username", claims.getSubject(),
//     "user.role", claims.get("role"),
//     "user.country", claims.get("country"),
//     "resource.author", article.getAuthor().getUsername(),
//     "resource.country", article.getCountry()
// );

    /**
     * Recursive evaluator
     */
    @SuppressWarnings("unchecked")
    private boolean evaluateNode(Object node, Map<String, Object> ctx) {

        if (node instanceof Map<?, ?> mapNode) {

            // ----- GROUP CONDITIONS -----

            if (mapNode.containsKey("allOf")) {
                List<Object> conditions = (List<Object>) mapNode.get("allOf");
                return conditions.stream()
                        .allMatch(cond -> evaluateNode(cond, ctx));
            }

            if (mapNode.containsKey("anyOf")) {
                List<Object> conditions = (List<Object>) mapNode.get("anyOf");
                return conditions.stream()
                        .anyMatch(cond -> evaluateNode(cond, ctx));
            }

            // ----- LEAF CONDITIONS -----

            if (mapNode.containsKey("eq")) {
                List<String> args = (List<String>) mapNode.get("eq");
                return Objects.equals(
                    resolve(args.get(0), ctx),
                    resolve(args.get(1), ctx)
                );
            }

            if (mapNode.containsKey("neq")) {
                List<String> args = (List<String>) mapNode.get("neq");
                return !resolve(args.get(0), ctx)
                        .equals(resolve(args.get(1), ctx));
            }

            throw new IllegalArgumentException("Unsupported condition: " + mapNode);
        }

        throw new IllegalArgumentException("Invalid policy node: " + node);
    }

    /**
     * Resolve context key OR literal value
     */
    private String resolve(String key, Map<String, Object> ctx) {

        // If key exists in context → attribute
        if (ctx.containsKey(key)) {
            Object val = ctx.get(key);
            return val == null ? null : val.toString();
        }

        // Else treat as literal
        return key;
    }
}

