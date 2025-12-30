package com.entitlements.articles.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String msg) { super(msg); }
}