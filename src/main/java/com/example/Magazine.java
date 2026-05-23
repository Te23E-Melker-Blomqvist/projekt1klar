// Melker Blomqvist Te23E
// Klassen "Magazine" ärver från "Library"

package com.example;

public class Magazine extends Library {
    private int issueNumber;
    private String category;
    private int publishedYear;

    public Magazine(String id, String title, boolean isAvailable, int issueNumber, String category, int publishedYear) {
        super(id, title, isAvailable);
        this.issueNumber = issueNumber;
        this.category = category;
        this.publishedYear = publishedYear;
    }

    public String getInfo() {
        return "id:" + id + ", title" + title + ", nummer" + issueNumber + ", category" + category + ", publicerat år" + publishedYear + ", tillgänglig" + isAvailable;
    }
}
