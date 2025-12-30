package com.entitlements.articles.controller;

import com.entitlements.articles.DTO.CommentRequest;
import com.entitlements.articles.entity.CommentEntity;
import com.entitlements.articles.service.CommentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    @Autowired
    private CommentService commentService;

    // ---------------- Add comment ----------------
    @PreAuthorize("@abac.canComment(#request.articleId)")
    @PostMapping
    public CommentEntity addComment(@RequestBody CommentRequest request) {
        return commentService.addComment(request);
    }

    // ---------------- View comments for an article ----------------
    @GetMapping("/article/{articleId}")
    public List<CommentEntity> getCommentsForArticle(@PathVariable Long articleId) {
        return commentService.getCommentsForArticle(articleId);
    }
}

