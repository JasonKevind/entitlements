package com.entitlements.articles.service.Impl;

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
    protected final ObjectMapper mapper;
    private final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(AbacStrategy.class);
    protected AbacStrategy(
            ArticleRepository repo,
            ObjectMapper mapper
    ) {
        this.repo = repo;
        this.mapper = mapper;
    }

    /** TEMPLATE METHOD */
    public final boolean authorize(Long articleId, Claims claims) {

        ArticleEntity article = repo.findById(articleId)
                .orElseThrow(() -> new ForbiddenException("Article not found"));

        Map<String, Object> context = buildContext(claims, article);
        logger.info("AbacStrategy: authorize called for articleId: {}, context: {}", articleId, context);
        final String policyPath = getPolicyPath();
        return PolicyEngine.evaluate(loadPolicy(policyPath), context);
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
