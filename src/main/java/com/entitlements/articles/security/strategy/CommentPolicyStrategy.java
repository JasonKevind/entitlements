// package com.entitlements.articles.security.strategy;

// import com.entitlements.articles.entity.ArticleEntity;
// import com.entitlements.articles.security.AbacStrategy;
// import com.entitlements.articles.service.PolicyEngine;
// import com.entitlements.articles.repository.ArticleRepository;
// import com.fasterxml.jackson.databind.ObjectMapper;
// import io.jsonwebtoken.Claims;
// import org.springframework.stereotype.Component;
// import java.util.Map;

// @Component("COMMENT")
// public class CommentPolicyStrategy extends AbacStrategy {
   
//     protected CommentPolicyStrategy(ArticleRepository repo, PolicyEngine engine, ObjectMapper mapper) {
//         super(repo, engine, mapper);
//     }

//     @Override
//     protected String getPolicyPath() {
//         return "policies/comment-policy.json";
//     }

//     @Override
//     protected Map<String, Object> buildContext(Claims claims, ArticleEntity article) {
//         // TODO Auto-generated method stub
//         return Map.of(
//                 "user.role", claims.get("role"),
//                 "user.country", claims.get("country"),
//                 "resource.country", article.getCountry()
//         );
//     }

//     @Override
//     protected String getFailureMessage() {
//         return "You cannot comment on this article due to ABAC policy";
//     }
// }

