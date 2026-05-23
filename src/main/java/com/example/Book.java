// Melker Blomqvist Te23E
// Klassen "Book" ärver från "Library"


package com.example;

public class Book extends Library {
    private String author;
    private String genre;
    private int pages;

    public Book(String id, String title, boolean isAvailable, String author, String genre, int pages) {
        super(id, title, isAvailable);
        this.author = author;       
        this.genre = genre;
        this.pages = pages;
    }
    
    public String getInfo(){    
        return "id: " + id + ", title: " + title + ", author:" + author + ", genre:" + genre + ", pages:" + pages + ", tillgänglighet: " + isAvailable;
    }
}
