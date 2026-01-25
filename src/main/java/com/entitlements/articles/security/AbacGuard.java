// package com.entitlements.articles.security;
// import io.jsonwebtoken.Claims;

// import org.springframework.security.core.Authentication;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.stereotype.Component;

// import lombok.RequiredArgsConstructor;

// import java.util.Map;

// @Component("abac")
// @RequiredArgsConstructor
// public class AbacGuard {

//     private final Map<String, AbacStrategy> strategies;

//     public boolean canComment(Long articleId) {
//         return execute("COMMENT", articleId);
//     }

//     public boolean canDelete(Long articleId) {
//         return execute("DELETE", articleId);
//     }

//     private boolean execute(String action, Long id) {
//         Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//         Claims claims = (Claims) auth.getDetails();
//         System.out.println("AbacGuard executing action: " + action + " for articleId: " + id);
//         return strategies.get(action).authorize(id, claims);
//     }
// }

