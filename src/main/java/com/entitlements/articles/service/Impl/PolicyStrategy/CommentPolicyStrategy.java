package com.entitlements.articles.service.Impl.PolicyStrategy;

import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component("COMMENT")
public class CommentPolicyStrategy extends com.entitlements.articles.service.Impl.AbacStrategy {
   
    private final UserRepository userRepository;
    protected CommentPolicyStrategy(ArticleRepository repo,ObjectMapper mapper,UserRepository userRepository) {
        super(repo, mapper);
        this.userRepository = userRepository;
    }

    protected String getPolicyPath() {
        return "policies/comment-policy.json";
    }

    protected Map<String, Object> buildContext(Claims claims, ArticleEntity article) {
        // TODO Auto-generated method stub+
        return Map.of(
                "user.role", userRepository.findByUsername(claims.getSubject()).get().getRole(),
                "user.country", userRepository.findByUsername(claims.getSubject()).get().getCountry(),
                "resource.country", article.getCountry()
        );
    }

    protected String getFailureMessage() {
        return "You cannot comment on this article due to ABAC policy";
    }
}

