package com.entitlements.articles.service.Impl;

import com.entitlements.articles.DTO.ArticleRequest;
import com.entitlements.articles.entity.ArticleEntity;
import com.entitlements.articles.entity.UserEntity;
import com.entitlements.articles.exceptions.ForbiddenException;
import com.entitlements.articles.repository.ArticleRepository;
import com.entitlements.articles.repository.UserRepository;
import com.entitlements.articles.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;
    public List<ArticleEntity> getAllArticles() {
        return articleRepository.findAll();
    }

    public ArticleEntity publishArticle(ArticleRequest request) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UserEntity author = userRepository.findByUsername(username)
                .orElseThrow(() -> new ForbiddenException("User not found"));

        ArticleEntity article = new ArticleEntity();
        article.setContent(request.getContent());
        article.setAuthor(author);
        article.setCountry(author.getCountry()); // Country automatically from user

        return articleRepository.save(article);
    }
    public void deleteArticle(Long id) {
        ArticleEntity article = articleRepository.findById(id)
                .orElseThrow(() -> new ForbiddenException("Article not found"));
        articleRepository.delete(article);
    }
}
