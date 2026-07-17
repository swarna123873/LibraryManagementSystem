package com.crimsonlogic.library.operations;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.crimsonlogic.library.entity.Book;
import com.crimsonlogic.library.exception.BookNotFoundException;

public class LibraryOperations {


    private HashMap<Integer, Book> bookMap;


    public LibraryOperations() {

        bookMap = new HashMap<>();
    }


    // Add Book using put()

    public boolean addBook(Book book) {

        if(bookMap.containsKey(book.getBookId())) {

            return false;
        }

        bookMap.put(book.getBookId(), book);

        return true;
    }



    // Search Book using get()

    public Book searchBook(int bookId) {

        Book book = bookMap.get(bookId);

        if(book == null) {

            throw new BookNotFoundException(
                    "Book with ID " + bookId + " not found");
        }

        return book;
    }



    // Update Book Price

    public void updatePrice(int bookId, double newPrice) {

        Book book = searchBook(bookId);

        book.setPrice(newPrice);
    }



    // Issue Book

    public void issueBook(int bookId) {

        Book book = searchBook(bookId);


        if(book.isIssuedStatus()) {

            System.out.println("Book already issued");

        } else {

            book.setIssuedStatus(true);

            System.out.println("Book issued successfully");
        }
    }



    // Return Book

    public void returnBook(int bookId) {

        Book book = searchBook(bookId);


        if(book.isIssuedStatus()) {

            book.setIssuedStatus(false);

            System.out.println("Book returned successfully");

        } else {

            System.out.println("Book was not issued");
        }
    }




    // Remove Book

    public void removeBook(int bookId) {

        if(!bookMap.containsKey(bookId)) {

            throw new BookNotFoundException(
                    "Cannot remove. Book not found");
        }


        bookMap.remove(bookId);

        System.out.println("Book removed successfully");
    }





    // Display Books using entrySet()

    public void displayBooks() {


        if(bookMap.isEmpty()) {

            System.out.println("Library is empty");
            return;
        }


        for(Map.Entry<Integer, Book> entry : bookMap.entrySet()) {


            System.out.println(
                    "Book ID : " + entry.getKey());

            System.out.println(
                    entry.getValue());

            System.out.println("----------------------");
        }
    }




    // Display Available Books

    public void displayAvailableBooks() {


        for(Book book : bookMap.values()) {


            if(!book.isIssuedStatus()) {

                System.out.println(book);
            }
        }
    }





    // Count books

    public int countBooks() {

        return bookMap.size();
    }




    // Clear Library

    public void clearLibrary() {

        bookMap.clear();

        System.out.println("All books removed");
    }





    // Category wise book count using HashMap

    public HashMap<String,Integer> countCategoryWise() {


        HashMap<String,Integer> categoryMap = new HashMap<>();


        for(Book book : bookMap.values()) {


            String category = book.getCategory();


            categoryMap.put(
                    category,
                    categoryMap.getOrDefault(category,0)+1
            );
        }


        return categoryMap;
    }





    // Find costliest book

    public Book findCostliestBook() {


        Book costliest = null;


        for(Book book : bookMap.values()) {


            if(costliest == null ||
                    book.getPrice() > costliest.getPrice()) {


                costliest = book;
            }
        }


        return costliest;
    }





    // Sort books by title

    public List<Book> sortByTitle() {


        List<Book> books =
                new ArrayList<>(bookMap.values());


        books.sort(
                Comparator.comparing(Book::getTitle)
        );


        return books;
    }





    // Sort books by price

    public List<Book> sortByPrice() {


        List<Book> books =
                new ArrayList<>(bookMap.values());


        books.sort(
                Comparator.comparingDouble(Book::getPrice)
        );


        return books;
    }





    // Demonstrating Book as HashMap Key

    public void bookAsHashMapKeyDemo() {


        HashMap<Book,String> map = new HashMap<>();


        for(Book book : bookMap.values()) {

            map.put(book,"Library Book");
        }


        System.out.println(map);
    }

}