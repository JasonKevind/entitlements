package com.entitlements.articles.service.Impl;

import com.entitlements.articles.DTO.CommentRequest;
import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.entity.CommentEntity;
import com.entitlements.articles.entity.UserEntity;
import com.entitlements.articles.exceptions.ForbiddenException;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.repository.CommentRepository;
import com.entitlements.articles.repository.UserRepository;
import com.entitlements.articles.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService{

    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    public CommentEntity addComment(CommentRequest request) {

        ArticleEntity article = articleRepository.findById(request.getArticleId())
                .orElseThrow(() -> new ForbiddenException("Article not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UserEntity commenter = userRepository.findByUsername(username)
                .orElseThrow(() -> new ForbiddenException("User not found"));

        CommentEntity comment = new CommentEntity();
        comment.setArticle(article);
        comment.setCommenter(commenter);
        comment.setText(request.getText());

        return commentRepository.save(comment);
    }

    public List<CommentEntity> getCommentsForArticle(Long articleId) {
        ArticleEntity article = articleRepository.findById(articleId)
                .orElseThrow(() -> new ForbiddenException("Article not found"));
        return commentRepository.findByArticle(article);
    }
}
