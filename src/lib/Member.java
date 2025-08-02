package lib;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private String memberId;
    private List<Book> borrowedBooks = new ArrayList<>();

    public void setName(String name) {
        this.name = name;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return memberId;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    /*
    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.borrow(); // mark book as unavailable
            System.out.println(name + " borrowed \"" + book.getTitle() + "\".");
        }
        else {
            System.out.println("Sorry, the book \"" + book.getTitle() + "\" is not available.");

        }
    }

    */


    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            borrowedBooks.remove(book);
            book.returnBook(); // mark book as available
            System.out.println(name + " returned \"" + book.getTitle() + "\".");
        }
        else {
            System.out.println("This book was not borrowed by " + name + ".");

        }
    }

}

