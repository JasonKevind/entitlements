package com.entitlements.articles.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentRequest {

    private Long articleId;
    private String text;
}
