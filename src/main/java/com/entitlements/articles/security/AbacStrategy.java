package com.entitlements.articles.security;

import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.exceptions.ForbiddenException;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.service.PolicyEngine;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import org.springframework.core.io.ClassPathResource;

import java.util.Map;

public abstract class AbacStrategy {

    protected final ArticleRepository repo;
    protected final PolicyEngine engine;
    protected final ObjectMapper mapper;

    protected AbacStrategy(
            ArticleRepository repo,
            PolicyEngine engine,
            ObjectMapper mapper
    ) {
        this.repo = repo;
        this.engine = engine;
        this.mapper = mapper;
    }

    /** TEMPLATE METHOD */
    public final boolean authorize(Long articleId, Claims claims) {

        ArticleEntity article = repo.findById(articleId)
                .orElseThrow(() -> new ForbiddenException("Article not found"));

        Map<String, Object> context = buildContext(claims, article);
        final String policyPath = getPolicyPath();
        boolean allowed = engine.evaluate(loadPolicy(policyPath), context);
        
        if (!allowed) {
            throw new ForbiddenException(getFailureMessage());
        }
        return true;
    }

    /** HOOK METHODS */
    protected abstract String getPolicyPath();

    protected abstract Map<String, Object> buildContext(Claims claims, ArticleEntity article);

    protected abstract String getFailureMessage();

    /** SHARED POLICY LOADER */
    private Map<String, Object> loadPolicy(String path) {
        try {
            return mapper.readValue(
                    new ClassPathResource(path).getInputStream(),
                    Map.class
            );
        } catch (Exception e) {
            throw new ForbiddenException("Failed to load policy: " + path);
        }
    }
}
