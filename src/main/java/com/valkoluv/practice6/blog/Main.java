package com.valkoluv.practice6.blog;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Article article = new Article("Java Active Record", "Text about AR");
        article.save();

        Comment comment1 = new Comment(article.getId(), "Good post");
        comment1.save();

        Comment comment2 = new Comment(article.getId(), "Thanks");
        comment2.save();

        Article fetchedArticle = Article.findById(article.getId());
        System.out.println(fetchedArticle);

        List<Comment> comments = fetchedArticle.getComments();
        for (Comment c : comments) {
            System.out.println(" - " + c);
        }

        article.delete();
        System.out.println("After delete:");
        System.out.println("Article exists: " + (Article.findById(article.getId()) != null));
        System.out.println("Comments count: " + Comment.findByArticleId(article.getId()).size());
    }
}