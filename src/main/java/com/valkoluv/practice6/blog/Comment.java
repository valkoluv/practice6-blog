package com.valkoluv.practice6.blog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Comment {
    private static final Map<String, Comment> database = new HashMap<>();

    private String id;
    private String articleId;
    private String text;

    public Comment(String articleId, String text) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.articleId = articleId;
        this.text = text;
    }

    public String getId() { return id; }
    public String getArticleId() { return articleId; }
    public String getText() { return text; }

    public void setText(String text) { this.text = text; }

    public void save() {
        database.put(this.id, this);
    }

    public void delete() {
        database.remove(this.id);
    }

    public static List<Comment> findByArticleId(String articleId) {
        List<Comment> result = new ArrayList<>();
        for (Comment comment : database.values()) {
            if (comment.getArticleId().equals(articleId)) {
                result.add(comment);
            }
        }
        return result;
    }

    public static void deleteByArticleId(String articleId) {
        List<String> idsToRemove = new ArrayList<>();
        for (Comment comment : database.values()) {
            if (comment.getArticleId().equals(articleId)) {
                idsToRemove.add(comment.getId());
            }
        }
        for (String id : idsToRemove) {
            database.remove(id);
        }
    }

    @Override
    public String toString() {
        return "Comment{id='" + id + "', text='" + text + "'}";
    }
}