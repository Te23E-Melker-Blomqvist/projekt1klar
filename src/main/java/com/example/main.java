// Melker Blomqvist Te23E
// Main klassen för allt i projektet
// Här kan man hämta, skriva ut, och lägga till magasin eller böcker.


package com.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

import kong.unirest.Unirest;
import kong.unirest.HttpResponse;
import kong.unirest.UnirestException;

import java.util.ArrayList;


public class main {
    public static void main(String[] args) {


        String baseURL = "http://10.151.168.5:3141/";
        Gson gson = new Gson();
    
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Magazine> magazines = new ArrayList<>();

        boolean program = true; 

        while (program) {
            IO.println("""
                1. Hämta böcker
                2. Hämta magasin
                3. Skriv ut bok
                4. Skriv ut magasin
                5. Lägg till bok
                6. Lägg till magasin
                7. Avsluta
                """);

            String input = IO.readln("Välj ett alternativ: ");
            int val;

            try {
                val = Integer.parseInt(input);
            } 
            catch (NumberFormatException e) {
                IO.println("Ogiltigt alternativ. Ange en siffra från 1-7.");
                continue;
            }

            switch (val) {
                case 1:
                    IO.println("Hämtar böcker");
                    HttpResponse<String> booksResponse;
                     try {
                        booksResponse = Unirest.get(baseURL + "books").asString();
                    }
                    catch (UnirestException e) {
                        IO.println("Fel");
                        IO.println();
                        break;
                    }

                    int bookStatus = booksResponse.getStatus();
                    if (bookStatus != 200) {
                        IO.println("Fel vid hämtning av böcker. Status:" + bookStatus);
                        IO.println();
                        break;
                    }
                
                String booksBody = booksResponse.getBody();

                Type BookListType = new TypeToken<ArrayList<Book>>(){}.getType();
                books = gson.fromJson(booksBody, BookListType);

                IO.println("Böcker hämtade från bibliotek. Antal: " + books.size());
                break;
            
                case 2:
                    IO.println("hämtar magasin..");
                    HttpResponse<String> magazineResponse;
                    try {
                        magazineResponse = Unirest.get(baseURL + "magazines").asString();
                    }
                    catch (UnirestException e) {
                        IO.println("Fel");
                        break;
                    }

                    int magazineStatus = magazineResponse.getStatus();
                    if (magazineStatus != 200) {
                        IO.println("Fel vid hämtning av tidningar. Status:" + magazineStatus);
                        break;
                    }
                    
                    String magazinesBody = magazineResponse.getBody();

                    Type magazineListType = new TypeToken<ArrayList<Magazine>>(){}.getType();
                    magazines = gson.fromJson(magazinesBody, magazineListType);

                    IO.println("Tidningar hämtas från server. Antal:" + magazines.size());
                    break;

                case 3:
                    IO.println("Skriver ut böcker..");
                    if (books.isEmpty()) {
                        IO.println("Inga böcker finns");
                    } else {
                        IO.println("\n=== Böcker ===");
                        for (Book b : books) {
                            IO.println(b.getInfo());
                        }
                    }
                    break;

                case 4:
                   IO.println("Skriver ut magasin..");
                    if (magazines.isEmpty()) {
                        IO.println("Inga magasin finns");
                    } else {
                        IO.println("\n=== Magasin ===");
                        for (Magazine m : magazines) {
                            IO.println(m.getInfo());
                        }
                    }
                    break; 

                case 5:
                    IO.println("Lägger till en bok...");
                    String bookId = IO.readln("Ange id: ");
                    String bookTitle = IO.readln("Ange titel: ");
                    String bookAuthor = IO.readln("Ange författare: ");
                    String bookGenre = IO.readln("Ange genre: ");
                    int pages;
                    try {
                        pages = Integer.parseInt(IO.readln("Ange antal sidor: "));
                    }
                    catch (NumberFormatException e) {
                        IO.println("Felaktikt antal sidor");
                        break;
                    }

                    Book newBook = new Book(bookId, bookTitle, true, bookAuthor, bookGenre, pages);
                    books.add(newBook);
                    IO.println("Boken är tillagd i biblioteket.");
                    break;

                case 6:
                    IO.println("Lägger till magasin..");
                    String magazineId = IO.readln("Ange Id:");
                    String magazineTitle = IO.readln("Ange titel: ");

                    int issueNumber;
                    try {
                        issueNumber = Integer.parseInt(IO.readln("Ange nummer: "));
                    }
                    catch (NumberFormatException e) {
                        IO.println("Felaktigt nummr:");
                        break;
                    }

                    String category = IO.readln("Ange kategori: ");

                    int publishedYear;
                    try {
                        publishedYear = Integer.parseInt(IO.readln("Ange publiceringsår: "));
                    }
                    catch (NumberFormatException e) {
                        IO.println("Felaktigt år:");
                        break;
                    }

                    Magazine newMagazine = new Magazine(magazineId, magazineTitle, true, issueNumber, category, publishedYear);
                    magazines.add(newMagazine);
                    IO.println("Magasinet tillagt i biblioteket");
                    break;

                case 7:
                    program = false;
                    IO.println("Programmet avslutades.");
                    break;
                
                default:
                    IO.println("Ogiltigt val");
            }
        }
    }
}
