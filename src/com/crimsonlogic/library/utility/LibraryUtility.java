package com.crimsonlogic.library.utility;


import java.util.Scanner;

import com.crimsonlogic.library.entity.Book;
import com.crimsonlogic.library.operations.LibraryOperations;



public class LibraryUtility {


    private static LibraryOperations operations =
            new LibraryOperations();


    private static Scanner scanner =
            new Scanner(System.in);



    public static void startApplication() {


        int choice;


        do {


            displayMenu();


            System.out.print("Enter the function you want to perform : ");

            choice = scanner.nextInt();



            switch(choice) {


                case 1:

                    addBook();

                    break;


                case 2:

                    searchBook();

                    break;


                case 3:

                    updatePrice();

                    break;


                case 4:

                    issueBook();

                    break;


                case 5:

                    returnBook();

                    break;


                case 6:

                    removeBook();

                    break;


                case 7:

                    operations.displayBooks();

                    break;


                case 8:

                    System.out.println(
                            "Total Books : "
                                    + operations.countBooks());

                    break;


                case 9:

                    operations.displayAvailableBooks();

                    break;


                case 10:

                    System.out.println(
                            operations.countCategoryWise());

                    break;


                case 11:

                    System.out.println(
                            operations.findCostliestBook());

                    break;


                case 12:

                    operations.clearLibrary();

                    break;


                case 0:

                    System.out.println("Application Closed");

                    break;


                default:

                    System.out.println("Invalid Choice");
            }


        }while(choice != 0);

    }






    private static void addBook() {


        System.out.print("How many books do you want to add : ");

        int numberOfBooks = scanner.nextInt();


        for(int i = 1; i <= numberOfBooks; i++) {


            System.out.println("\nEnter details for Book " + i);


            System.out.print("Book Id : ");
            int id = scanner.nextInt();


            scanner.nextLine();


            System.out.print("Title : ");
            String title = scanner.nextLine();



            System.out.print("Author : ");
            String author = scanner.nextLine();



            System.out.print("Category : ");
            String category = scanner.nextLine();



            System.out.print("Price : ");
            double price = scanner.nextDouble();



            Book book = new Book(
                    id,
                    title,
                    author,
                    category,
                    price
            );



            if(operations.addBook(book)) {

                System.out.println("Book added successfully");

            } else {

                System.out.println(
                        "Book with ID " + id + " already exists");
            }

        }


        System.out.println("\nAll books processed successfully");

    }





    private static void searchBook() {


        System.out.print("Enter Book ID : ");

        int id=scanner.nextInt();


        System.out.println(
                operations.searchBook(id));
    }





    private static void updatePrice() {


        System.out.print("Book ID : ");

        int id=scanner.nextInt();


        System.out.print("New Price : ");

        double price=scanner.nextDouble();


        operations.updatePrice(id,price);
    }




    private static void issueBook() {


        System.out.print("Book ID : ");

        int id=scanner.nextInt();


        operations.issueBook(id);
    }




    private static void returnBook() {


        System.out.print("Book ID : ");

        int id=scanner.nextInt();


        operations.returnBook(id);
    }




    private static void removeBook() {


        System.out.print("Book ID : ");

        int id=scanner.nextInt();


        operations.removeBook(id);
    }





    private static void displayMenu() {


        System.out.println("\n******* CRIMSONLOGIC PUBLIC LIBRARY *******");

        System.out.println("1. Add Book");

        System.out.println("2. Search Book");

        System.out.println("3. Update Price");

        System.out.println("4. Issue Book");

        System.out.println("5. Return Book");

        System.out.println("6. Remove Book");

        System.out.println("7. Display Books");

        System.out.println("8. Count Books");

        System.out.println("9. Display Available Books");

        System.out.println("10. Category Wise Count");

        System.out.println("11. Costliest Book");

        System.out.println("12. Clear Library");

        System.out.println("0. Exit");
    }

}