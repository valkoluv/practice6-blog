package com.valkoluv.practice6.blog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Article {
    private static final Map<String, Article> database = new HashMap<>();

    private String id;
    private String title;
    private String content;

    public Article(String title, String content) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.title = title;
        this.content = content;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    public void save() {
        database.put(this.id, this);
    }

    public void delete() {
        database.remove(this.id);
        Comment.deleteByArticleId(this.id);
    }

    public static Article findById(String id) {
        return database.get(id);
    }

    public static List<Article> findAll() {
        return new ArrayList<>(database.values());
    }

    public List<Comment> getComments() {
        return Comment.findByArticleId(this.id);
    }

    @Override
    public String toString() {
        return "Article{id='" + id + "', title='" + title + "'}";
    }
}