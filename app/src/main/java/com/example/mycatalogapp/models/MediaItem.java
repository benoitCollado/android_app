package com.example.mycatalogapp.models;

public class MediaItem {
    private String id;
    private String title;
    private String type; // "livre" ou "film"
    private String description;
    private String imageUrl;

    public MediaItem() {} // Nécessaire pour Firebase

    public MediaItem(String id, String title, String type, String description, String imageUrl) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
}
