package com.entitlements.articles.service.Impl;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.entitlements.articles.service.AbacGuard;
import lombok.RequiredArgsConstructor;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AbacGuardImpl implements AbacGuard{

    private final Map<String, AbacStrategy> strategies;
    private final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(AbacGuardImpl.class);
    public boolean canComment(Long articleId) {
        logger.info("AbacGuardImpl: canComment  for articleId: {} starting", articleId);
        return execute("COMMENT", articleId);
    }

    public boolean canDelete(Long articleId) {
        logger.info("AbacGuardImpl: canDelete  for articleId: {} starting", articleId);
        return execute("DELETE", articleId);
    }

    private boolean execute(String action, Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Claims claims = (Claims) auth.getDetails();
        logger.info("AbacGuardImpl: execute called with action: {}, articleId: {}, claims subject: {}", action, id, claims.getSubject());        
        return strategies.get(action).authorize(id, claims);
    }
}

