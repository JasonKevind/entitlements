package com.entitlements.articles.service;

import java.util.List;

import com.entitlements.articles.DTO.ArticleRequest;
import com.entitlements.articles.entity.ArticleEntity;

public interface ArticleService {
    public ArticleEntity publishArticle(ArticleRequest request);
    public void deleteArticle(Long id);
    public List<ArticleEntity> getAllArticles();
}