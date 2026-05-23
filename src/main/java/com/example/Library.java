// Melker Blomqvist Te23E
// Basklass "Library" för klasserna "book" och "magazine"


package com.example;

public class Library {
   protected String id;
   protected String title;
   protected boolean isAvailable;

   public Library(String id, String title, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
   }
}