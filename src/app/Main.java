package app;

import library.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

 class Test {

     public static User login(List<User> users, Scanner scanner) {


         System.out.print("Username: ");
         String username = scanner.nextLine();

         System.out.print("Password: ");
         String password = scanner.nextLine();

         for (User user : users) {
             if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                 System.out.println("Login successful as " + user.getRole());
                 return user;
             }
         }

         System.out.println("Invalid credentials.");
         return null;
     }
 }


     //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
     public class Main {
         public static void main(String[] args) {
             Scanner scanner = new Scanner(System.in);


             List<User> users = new ArrayList<>();

             // dummy hardcoded for testing
             users.add(new Admin("Alice", "admin1", "pass123"));
             users.add(new MemberUser("Bob", "bob88", "bobpass"));
             users.add(new MemberUser("Charlie", "charlie", "charlie123"));
             int count = 0;

             User loggedInUser = null;
             while(loggedInUser == null) {
                 loggedInUser = Test.login(users,scanner);
                 count++;
                 if (count==3) {
                     System.out.println("Too much trial");
                     break;
                 }
             }

             // Role-based menu
             if (loggedInUser.getRole().equals("admin")) {
                 System.out.println("Welcome Admin " + loggedInUser.getName());
                 // show admin menu like add/remove book
             } else if (loggedInUser.getRole().equals("member")) {
                 System.out.println("Welcome Member " + loggedInUser.getName());
                 // show member menu like borrow/return book
             }

         }


     }


        /*
        Scanner scanner = new Scanner(System.in);

        Library library = new Library();

        // Load books when app starts
        library.loadBooksFromFile("books.txt");

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    break;
                case 2:
                    System.out.print("Member Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Member ID: ");
                    String id = scanner.nextLine();
                    library.addMember(new Member(name, id));
                    break;
                case 3:
                    System.out.print("Member ID: ");
                    String borrower = scanner.nextLine();
                    System.out.print("Book Title: ");
                    String borrowTitle = scanner.nextLine();
                    library.borrowBook(borrower, borrowTitle);
                    break;
                case 4:
                    System.out.print("Member ID: ");
                    String returner = scanner.nextLine();
                    System.out.print("Book Title: ");
                    String returnTitle = scanner.nextLine();
                    library.returnBook(returner, returnTitle);
                    break;
                case 5:
                    // Save books when app ends
                    library.saveBooksToFile("data/books.txt");
                    System.out.println("Goodbye!");
                    return; // exit the program
                default:
                    System.out.println("Invalid choice!");
            }
        }



    }
}

         */