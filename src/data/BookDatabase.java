package data;

import lib.Book;

import java.util.ArrayList;
import java.util.List;

// temp in memory database
public class BookDatabase {
    private static final List<Book> books = new ArrayList<>();

    static  {
        // add dummy book data
        books.add(new Book("Harry Potter", "J.K. Rowling", "a123", "Fantasy"));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "b123", "Drama"));
        books.add(new Book("1984", "George Orwell", "c123", "Horror"));
    }

    public static List<Book> getAllBooks() {
        return books;
    }

    public static void addBook(Book book) {
        books.add(book);
    }



}
