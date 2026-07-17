package com.crimsonlogic.library.entity;

import java.util.Objects;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private double price;
    private boolean issuedStatus;

    public Book() {
    }

    public Book(int bookId, String title, String author, String category, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.issuedStatus = false;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isIssuedStatus() {
        return issuedStatus;
    }

    public void setIssuedStatus(boolean issuedStatus) {
        this.issuedStatus = issuedStatus;
    }


    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", issuedStatus=" + issuedStatus +
                '}';
    }


    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;

        if(obj == null || getClass() != obj.getClass())
            return false;

        Book book = (Book) obj;

        return bookId == book.bookId;
    }


    @Override
    public int hashCode() {

        return Objects.hash(bookId);
    }
}