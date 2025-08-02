package javafx;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lib.Book;
import data.BookDatabase;

import java.util.List;
import java.util.Optional;

public class MemberDashboardView {

    private final Stage stage;
    private final String username;

    public MemberDashboardView(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public void show() {

        // Top title
        Label titleLabel = new Label("Welcome, " + username + "!");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Buttons
        Button viewBooksBtn = new Button("View Books");
        Button borrowBookBtn = new Button("Borrow Book");
        Button returnBookBtn = new Button("Return Book");
        Button logoutBtn = new Button("Logout");

        viewBooksBtn.setOnAction(e -> {

            new ViewBooksWindow().show();

        });

        borrowBookBtn.setOnAction(e -> {
            List<Book> availableBooks = BookDatabase.getAllBooks().stream()
                    .filter(book -> !book.isBorrowed())
                    .toList();

            if (availableBooks.isEmpty()) {
                showAlert("All books are already borrowed.");
                return;
            }

            ChoiceDialog<Book> dialog = new ChoiceDialog<>(availableBooks.get(0), availableBooks);
            dialog.setTitle("Borrow Book");
            dialog.setHeaderText("Select a book to borrow:");

            Optional<Book> result = dialog.showAndWait();
            result.ifPresent(book -> {
                boolean success = book.borrowBook();
                if (success) {
                    showAlert("✅ You have borrowed \"" + book.getTitle() + "\".");
                } else {
                    showAlert("⚠️ This book is already borrowed.");
                }
            });
        });


        returnBookBtn.setOnAction(e -> {
            // Filter only borrowed books
            List<Book> borrowedBooks = BookDatabase.getAllBooks().stream()
                    .filter(Book::isBorrowed)
                    .toList();

            if (borrowedBooks.isEmpty()) {
                showAlert("You have no borrowed books to return.");
                return;
            }

            // Let the user choose which borrowed book to return
            ChoiceDialog<Book> dialog = new ChoiceDialog<>(borrowedBooks.get(0), borrowedBooks);
            dialog.setTitle("Return Book");
            dialog.setHeaderText("Select a book to return:");

            Optional<Book> result = dialog.showAndWait();
            result.ifPresent(book -> {
                boolean success = book.returnBook();
                if (success) {
                    showAlert("✅ You have successfully returned \"" + book.getTitle() + "\".");
                } else {
                    showAlert("⚠️ This book was not marked as borrowed.");
                }
            });
        });



        // Layout
            VBox root = new VBox(15); // vertical spacing
            root.setPadding(new Insets(20));
            root.setStyle("-fx-alignment: center;");

            // Button layout
            FlowPane buttonLayout = new FlowPane(10, 10); // horizontal & vertical gaps
            buttonLayout.getChildren().addAll(viewBooksBtn, borrowBookBtn, returnBookBtn, logoutBtn);
            buttonLayout.setStyle("-fx-alignment: center;");

            // Add to main layout
            root.getChildren().addAll(titleLabel, buttonLayout);

            Scene scene = new Scene(root, 400, 250);
            stage.setTitle("Library Dashboard");
            stage.setScene(scene);
            stage.show();
        }



    // helper method for above
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
