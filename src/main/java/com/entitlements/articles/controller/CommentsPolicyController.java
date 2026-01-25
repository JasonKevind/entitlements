package com.entitlements.articles.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.entitlements.articles.service.AbacGuard;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentsPolicyController {

    private final AbacGuard abacGuard;

    @Cacheable(value = "userCache",key = "#username + ':' + #articleId")
    @GetMapping("/post")
    public ResponseEntity<Boolean> canComment(@RequestParam Long articleId,@AuthenticationPrincipal String username) {
        System.out.println("Checking comment permission for user: " + username);
        return ResponseEntity.ok().body(abacGuard.canComment(articleId));
    }

    @Cacheable(value = "userCache",key = "#username + ':' + #articleId")
    @GetMapping("/delete")
    public ResponseEntity<Boolean> canDelete(@RequestParam Long articleId,@AuthenticationPrincipal String username) {
        return ResponseEntity.ok().body(abacGuard.canDelete(articleId));
    }
    
}
