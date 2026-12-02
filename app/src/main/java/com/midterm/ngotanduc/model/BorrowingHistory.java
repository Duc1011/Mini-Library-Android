package com.midterm.ngotanduc.model;

public class BorrowingHistory {
    private int id;
    private int bookId;
    private String bookTitle;
    private long borrowDate;
    private long dueDate;
    private long returnDate;
    private String status; // "Active", "Overdue", "Returned"

    public BorrowingHistory() {
    }

    public BorrowingHistory(int id, int bookId, String bookTitle, long borrowDate,
                            long dueDate, long returnDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public long getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(long borrowDate) {
        this.borrowDate = borrowDate;
    }

    public long getDueDate() {
        return dueDate;
    }

    public void setDueDate(long dueDate) {
        this.dueDate = dueDate;
    }

    public long getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(long returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getDaysRemaining() {
        long currentTime = System.currentTimeMillis();
        long diff = dueDate - currentTime;
        return (int) (diff / (1000 * 60 * 60 * 24));
    }
}

