package com.entitlements.articles.security;

import io.jsonwebtoken.Claims;

public interface AbacStrategy {
    boolean authorize(Long resourceId, Claims claims);
}

