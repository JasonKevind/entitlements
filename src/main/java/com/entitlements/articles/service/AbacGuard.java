package com.entitlements.articles.service;

public interface AbacGuard {
    
    public boolean canComment(Long articleId);
    public boolean canDelete(Long articleId);
}