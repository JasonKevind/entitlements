package com.entitlements.articles.service;

import java.util.List;

import com.entitlements.articles.DTO.CommentRequest;
import com.entitlements.articles.entity.CommentEntity;

public interface CommentService {
    public CommentEntity addComment(CommentRequest request);
    public List<CommentEntity> getCommentsForArticle(Long articleId);
}
