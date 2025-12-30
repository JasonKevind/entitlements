package com.entitlements.articles.security.strategy;

import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.security.AbacStrategy;
import com.entitlements.articles.service.PolicyEngine;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.exceptions.ForbiddenException;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import java.util.Map;

@Component("COMMENT")
@RequiredArgsConstructor
public class CommentPolicyStrategy implements AbacStrategy {

    private final ArticleRepository repo;
    private final PolicyEngine engine;
    private final ObjectMapper mapper;

    public boolean authorize(Long id, Claims c) {
        ArticleEntity a = repo.findById(id)
                .orElseThrow(() -> new ForbiddenException("Article not found"));

        Map<String, Object> ctx = Map.of(
                "user.role", c.get("role"),
                "user.country", c.get("country"),
                "resource.country", a.getCountry()
        );

        boolean allowed = engine.evaluate(load("policies/comment-policy.json"), ctx);
        System.out.println("CommentPolicyStrategy authorize result: " + allowed);
        if (!allowed) {
            throw new ForbiddenException("You cannot comment on this article due to ABAC policy");
        }
        return allowed;
    }

    private Map<String, Object> load(String path) {
        try {
            return mapper.readValue(
                    new ClassPathResource(path).getInputStream(), Map.class
            );
        } catch (Exception e) {
            throw new ForbiddenException("Failed to load policy: " + path);
        }
    }
}

