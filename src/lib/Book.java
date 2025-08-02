package lib;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Book {

    private final StringProperty title;
    private final StringProperty author;
    private final StringProperty isbn;
    private final StringProperty genre;

    private boolean isBorrowed = false;

    public Book(String title, String author, String isbn, String genre) {
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.isbn = new SimpleStringProperty(isbn);
        this.genre = new SimpleStringProperty(genre);
    }

    public String getTitle() { return title.get(); }
    public void setTitle(String title) { this.title.set(title); }

    public String getAuthor() { return author.get(); }
    public void setAuthor(String author) { this.author.set(author); }

    public String getIsbn() { return isbn.get(); }
    public void setIsbn(String isbn) { this.isbn.set(isbn); }

    public String getGenre() { return genre.get(); }
    public void setGenre(String genre) { this.genre.set(genre); }

    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }

    // Property Methods (used by TableView)
    public StringProperty titleProperty() { return title; }
    public StringProperty authorProperty() { return author; }
    public StringProperty isbnProperty() { return isbn; }
    public StringProperty genreProperty() { return genre; }

    // Borrow logic
    public boolean borrowBook() {
        if (!isBorrowed) {
            isBorrowed = true;
            return true;
        }
        return false;
    }

    // Return logic
    public boolean returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "📖 " + getTitle() + " by " + getAuthor() + " (" + getGenre() + ")";
    }
}
