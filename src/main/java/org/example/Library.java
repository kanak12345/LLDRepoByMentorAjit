package org.example;


import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Books> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private static volatile Library instance = null;
    private FineStrategy fineStrategys;

    private Library() {}

    public static Library getInstance(){
        if(instance == null){
            synchronized(Library.class) {
                if (instance == null) {
                    instance = new Library();
                }
            }
        }
        return null;
    }

    public void addBooks(Books book){
        books.add(book);
    }

    public void registerMember(Member member){
        members.add(member);
    }

    public void setFineStrategy(FineStrategy fineStrategy){
        fineStrategys = fineStrategy;

    }

    public Books searchByTitle(Books book){
        for (Books bok : books) {
            if (bok.getTitle().equalsIgnoreCase(book.getTitle()))
                return bok;
        }
        return null;
    }

    public Books searchByAuthor(Books book){
        for (Books bok : books) {
            if (bok.getAuthor().equalsIgnoreCase(book.getAuthor()))
                return bok;
        }
        return null;
    }



}
