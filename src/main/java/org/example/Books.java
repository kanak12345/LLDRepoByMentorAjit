package org.example;

import java.util.ArrayList;
import java.util.List;

public class Books {

    private String author;
    private String title;
    private List<BooksCopy> booksCopies;
    private String ISBN;

    public Books(String author, String title , String ISBN) {
        this.author = author;
        this.title = title;
        booksCopies = new ArrayList<>();
        this.ISBN = ISBN;
    }

    public void addCopy(BooksCopy booksCopy){
        booksCopies.add(booksCopy);
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getISBN() {
        return ISBN;
    }

    public BooksCopy getAvailableBooksCopies() {
        for(BooksCopy booksCopy : booksCopies){
            if(booksCopy.isAvailable()){
                return booksCopy;
            }
        }
        return null;
    }
}
