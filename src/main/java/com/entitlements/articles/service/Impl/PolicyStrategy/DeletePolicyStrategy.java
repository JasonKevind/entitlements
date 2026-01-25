package com.entitlements.articles.service.Impl.PolicyStrategy;

import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component("DELETE")
public class DeletePolicyStrategy extends com.entitlements.articles.service.Impl.AbacStrategy {

    private final UserRepository userRepository;
    protected DeletePolicyStrategy(ArticleRepository repo,ObjectMapper mapper,UserRepository userRepository) {
        super(repo,mapper);
        this.userRepository = userRepository;
    }

    @Override
    protected String getPolicyPath() {
        return "policies/delete-policy.json";
    }

    @Override
    protected Map<String, Object> buildContext(Claims claims, ArticleEntity article) {
        // TODO Auto-generated method stub
        return Map.of(
    "user.username", claims.getSubject(),
    "user.role", userRepository.findByUsername(claims.getSubject()).get().getRole(),
    "user.country", userRepository.findByUsername(claims.getSubject()).get().getCountry(),
    "resource.author", article.getAuthor().getUsername(),
    "resource.country", article.getCountry()
    );

    }

    @Override
    protected String getFailureMessage() {
        return "You cannot delete this article due to ABAC policy";
    }

}

