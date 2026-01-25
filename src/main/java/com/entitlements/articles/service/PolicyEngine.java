package com.entitlements.articles.service;

import java.util.Map;
import com.entitlements.articles.service.Impl.NodeConditionStrategy.AllOfStrategy;
import com.entitlements.articles.service.Impl.NodeConditionStrategy.AnyOfStrategy;
import com.entitlements.articles.service.Impl.NodeConditionStrategy.EqStrategy;
import com.entitlements.articles.service.Impl.NodeConditionStrategy.NeqStrategy;

public class PolicyEngine {

    /**
     * Entry point
     */
    private final static Map<String, NodeCondition> nodeCondition=Map.of(
        "allOf", new AllOfStrategy(),
        "anyOf", new AnyOfStrategy(),
        "eq", new EqStrategy(),
        "neq", new NeqStrategy()
    );
    private final static org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(PolicyEngine.class);
    public static boolean evaluate(Map<String, Object> policy, Map<String, Object> context) {
        return evaluateNode(policy, context);
    }
//     Map.of(
//     "user.username", claims.getSubject(),
//     "user.role", claims.get("role"),
//     "user.country", claims.get("country"),
//     "resource.author", article.getAuthor().getUsername(),
//     "resource.country", article.getCountry()
// );

// {
//   "anyOf": [
//     { "allOf": [
//       { "eq": ["user.role", "SUPER_USER"] }
//     ]},
//     { "allOf": [
//       { "eq": ["user.role", "USER"] },
//       { "eq": ["user.country", "resource.country"] }
//     ]}
//   ]
// }

// protected Map<String, Object> buildContext(Claims claims, ArticleEntity article) {
//         // TODO Auto-generated method stub
//         return Map.of(
//                 "user.role", claims.get("role"),
//                 "user.country", claims.get("country"),
//                 "resource.country", article.getCountry()
//         );
//     }

    /**
     * Recursive evaluator
     */
    @SuppressWarnings("unchecked")
    public static boolean evaluateNode(Object node, Map<String, Object> ctx) {

        if (node instanceof Map<?, ?> mapNode) {

            // ----- GROUP CONDITIONS -----
            StringBuffer condition= new StringBuffer();
            mapNode.keySet().forEach(cond->{
                condition.append(cond);
                // List<Object> conditions = (List<Object>) mapNode.get(condition);
                // return nodeCondition.evaluate(node, ctx, conditions);
            });
            NodeCondition currNodeCondition=nodeCondition.get(condition.toString()); 
            logger.info("Evaluating condition: {}", condition.toString());
            boolean result=currNodeCondition.evaluate(node, ctx, mapNode);
            logger.info("Result of condition {} : {}", condition.toString(), result);
            return result;
            // if (mapNode.containsKey("allOf")) {
            //     List<Object> conditions = (List<Object>) mapNode.get("allOf");
            //     return conditions.stream()
            //             .allMatch(cond -> evaluateNode(cond, ctx));
            // }

            // if (mapNode.containsKey("anyOf")) {
            //     List<Object> conditions = (List<Object>) mapNode.get("anyOf");
            //     return conditions.stream()
            //             .anyMatch(cond -> evaluateNode(cond, ctx));
            // }

            // // ----- LEAF CONDITIONS -----

            // if (mapNode.containsKey("eq")) {
            //     List<String> args = (List<String>) mapNode.get("eq");
            //     return Objects.equals(
            //         resolve(args.get(0), ctx),
            //         resolve(args.get(1), ctx)
            //     );
            // }

            // if (mapNode.containsKey("neq")) {
            //     List<String> args = (List<String>) mapNode.get("neq");
            //     return !resolve(args.get(0), ctx)
            //             .equals(resolve(args.get(1), ctx));
            // }

        }

        throw new IllegalArgumentException("Invalid policy node: " + node);
    }

    /**
     * Resolve context key OR literal value
     */
    private static String resolve(String key, Map<String, Object> ctx) {

        // If key exists in context → attribute
        if (ctx.containsKey(key)) {
            Object val = ctx.get(key);
            return val == null ? null : val.toString();
        }

        // Else treat as literal
        return key;
    }
}

