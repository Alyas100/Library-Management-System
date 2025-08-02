//package lib;
//
//import java.io.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Library {
//    private List<Book> books = new ArrayList<>();
//    private List<Member> members = new ArrayList<>();
//
//    public List<Book> getBooks() {
//        return books;
//    }
//
//    public void addBook(Book book) {
//        books.add(book);
//    }
//
//    public void addMember(Member member) {
//        members.add(member);
//    }
//
//    // Find a book by title
//    public Book findBook(String title) {
//        for (Book book : books) {
//            if (book.getTitle().equalsIgnoreCase(title)) {
//                return book;
//            }
//        }
//        return null;
//    }
//
//    // Find a member by ID
//    public Member findMember(String memberId) {
//        for (Member member : members) {
//            if (member.getMemberId().equals(memberId)) {
//                return member;
//            }
//        }
//        return null;
//    }
//
//    // member borrows a book
//    public void borrowBook(String memberId, String bookTitle) {
//        Member member = findMember(memberId);
//        Book book = findBook(bookTitle);
//
//        if (member == null) {
//            System.out.println("Member with ID " + memberId + " not found.");
//        } else if (book == null) {
//            System.out.println("Book \"" + bookTitle + "\" not found.");
//        } else {
//            member.borrowBook(book);
//
//        }
//    }
//
//    // Member returns a book
//    public void returnBook(String memberId, String bookTitle) {
//        Member member = findMember(memberId);
//        Book book = findBook(bookTitle);
//
//        if (member == null) {
//            System.out.println("Member with ID " + memberId + " not found.");
//        } else if (book == null) {
//            System.out.println("Book \"" + bookTitle + "\" not found.");
//        } else {
//            member.returnBook(book);
//        }
//    }
//
//    // Display all books
//    public void listBooks() {
//        System.out.println("=== Book List ===");
//        for (Book book : books) {
//            System.out.println("- " + book.getTitle() + " (" + (book.getAvailable() ? "Available" : "Borrowed") + ")");
//        }
//    }
//
//    // Display all members
//    public void listMembers() {
//        System.out.println("=== Member List ===");
//        for (Member member : members) {
//            System.out.println("- " + member.getName() + " (ID: " + member.getMemberId() + ")");
//        }
//    }
//
//    // save books to file
//    public void saveBooksToFile(String filename) {
//
//            File file = new File(filename);
//            File parent = file.getParentFile();
//
//            if (parent != null && !parent.exists()) {
//                parent.mkdirs();  // creates parent folder here if needed
//            }
//
//        // write the books
//        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
//            for (Book book : books) {
//                writer.println(book.getTitle() + "," + book.getAuthor() + "," + book.getAvailable());
//            }
//            System.out.println("Books saved to " + filename);
//        } catch (IOException e) {
//            System.out.println("Error saving books: " + e.getMessage());
//
//        }
//
//
//    }
//
//
//    // load books from a file
//    public void loadBooksFromFile(String filename) {
//        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
//            String line;
//            while ((line = reader.readLine()) != null) {
//                String[] parts = line.split(",");
//                if (parts.length == 4) {
//                    String title = parts[0];
//                    String author = parts[1];
//                    String isbn = parts[2];
//                    boolean isAvailable = Boolean.parseBoolean(parts[3]);
//                    Book book = new Book(title, author, isbn);
//                    if (!isAvailable) book.borrow(); // mark as borrowed
//                    books.add(book);
//                }
//            }
//            System.out.println("Books loaded from " + filename);
//        } catch (IOException e) {
//            System.out.println("Error loading books: " + e.getMessage());
//        }
//    }
//
//
//
//
//}
