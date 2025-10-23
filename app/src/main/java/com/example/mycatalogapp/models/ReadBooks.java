package com.example.mycatalogapp.models;
import java.io.Serializable;

public class ReadBooks implements Serializable {
    private String id;

    private String bookId;

    private String userId;

    private boolean read;

    public ReadBooks(){}

    public ReadBooks(String id, String bookId, String userId, boolean read){
        this.id = id;
        this.bookId = bookId;
        this.userId = userId;
        this.read = read;

    }

    public String getId(){
        return this.id;
    }

    public String getBookId(){
        return this.bookId;
    }

    public String getUserId(){
        return this.userId;
    }

    public boolean getRead(){
        return this.read;
    }

    public void setRead(boolean read){
        this.read = read;
    }
}
