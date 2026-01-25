package com.entitlements.articles.controller;

import com.entitlements.articles.DTO.ArticleRequest;
import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    // ---------------- View all articles ----------------
    @GetMapping
    public List<ArticleEntity> viewAllArticles() {
        return articleService.getAllArticles();
    }

    // ---------------- Publish article ----------------
    @PostMapping
    public ArticleEntity publishArticle(@RequestBody ArticleRequest request) {
        return articleService.publishArticle(request);
    }

    // ---------------- Delete article ----------------
    //@PreAuthorize("@abac.canDelete(#id)")
    @DeleteMapping("/{id}")
    public void deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
    }
}

