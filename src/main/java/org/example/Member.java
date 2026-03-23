package org.example;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String name;

    private String memberId;

    private List<BorrowRecord> borrowBooks;


    public boolean canBorrowBooks(){
        return borrowBooks.size() < 3;
    }


    public void addBorrow(BorrowRecord record){
        borrowBooks.add(record);
    }


    public void removeBorrow(BorrowRecord record){
        borrowBooks.remove(record);
    }

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        borrowBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    public List<BorrowRecord> getBorrowBooks() {
        return borrowBooks;
    }
}
