package org.example;

import java.time.LocalDate;

public class BorrowRecord {

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private BooksCopy booksCopy;

    public Member getMember() {
        return member;
    }

    public BooksCopy getBooksCopy() {

        return booksCopy;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    private Member member;

    public BorrowRecord(Member member , BooksCopy booksCopy) {
        this.member = member;
        this.booksCopy = booksCopy;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(4);
    }

}
