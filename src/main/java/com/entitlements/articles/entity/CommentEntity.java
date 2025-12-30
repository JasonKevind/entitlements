package com.entitlements.articles.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "comments")
@Getter
@Setter
public class CommentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;

    @ManyToOne
    @JoinColumn(name = "article_id")
    @JsonBackReference
    private ArticleEntity article;

    @ManyToOne
    @JoinColumn(name = "commenter_id")
    private UserEntity commenter;
}
