package com.entitlements.articles.repository;

import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<CommentEntity, Long> {

    List<CommentEntity> findByArticle(ArticleEntity article);
}

