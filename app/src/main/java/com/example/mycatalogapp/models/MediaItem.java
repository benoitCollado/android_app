package com.example.mycatalogapp.models;

import android.util.Log;

import com.google.firebase.firestore.PropertyName;
public class MediaItem {
    private String id;
    private String title;
    private String type;
    private String description;
    private String imageUrl;

    private String author;

    private int year;

    public MediaItem() {}

    public MediaItem(String id, String title, String type, String description, String imageUrl, String author, int year) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.description = description;
        this.imageUrl = imageUrl;
        this.author = author;
        this.year = year;

        Log.d("Instanciation MediaItem :", "author : "+ this.author + " year :" + this.year );
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }

    public String getAuthor() {return author;}

    public int getYear() {return year;}

    public void setId(String id){
        this.id= id;
    }
}
