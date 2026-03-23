package org.example;

public class BooksCopy {
    private String copyId;
    private boolean isAvailable;


    public BooksCopy(String bookId) {
        this.copyId = bookId;
        this.isAvailable = true;
    }

    public void assignCopy() {
        isAvailable = false;
    }

    public void releaseCopy() {
        isAvailable = true;
    }

    public String getCopyId() {
        return copyId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
