package javafx;

import data.BookDatabase;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lib.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// ...



import java.util.List;
import java.util.stream.Collectors;

public class ViewBooksWindow {

    private ObservableList<Book> displayedBooks;


    public void show() {
        Stage window = new Stage();
        window.setTitle("View Books");
        window.initModality(Modality.APPLICATION_MODAL); // Blocks other windows until closed



        // TableView setup
        TableView<Book> tableView = new TableView<>();
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(cellData -> cellData.getValue().titleProperty());

        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(cellData -> cellData.getValue().authorProperty());

        TableColumn<Book, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(cellData -> cellData.getValue().genreProperty());

        tableView.getColumns().addAll(titleCol, authorCol, genreCol);

        // Load all books initially
        List<Book> allBooks = BookDatabase.getAllBooks();
        displayedBooks = FXCollections.observableArrayList(allBooks);
        tableView.setItems(displayedBooks);


        // Search bar (filter by author)
        TextField searchField = new TextField();
        searchField.setPromptText("Search by author...");

        // Dropdown (filter by genre)
        ComboBox<String> genreFilter = new ComboBox<>();
        genreFilter.getItems().addAll("All", "Fantasy", "Science Fiction", "Drama", "Horror");
        genreFilter.setValue("All");

        Button filterBtn = new Button("Filter");

        // Filter button action
        filterBtn.setOnAction(e -> {
            String searchText = searchField.getText().trim().toLowerCase();
            String selectedGenre = genreFilter.getValue();

            List<Book> filtered = allBooks.stream()
                    .filter(book -> book.getAuthor().toLowerCase().contains(searchText))
                    .filter(book -> selectedGenre.equals("All") || book.getGenre().equalsIgnoreCase(selectedGenre))
                    .collect(Collectors.toList());

            displayedBooks.setAll(filtered);
        });

        // Layout for filters
        HBox filterBox = new HBox(10, searchField, genreFilter, filterBtn);
        filterBox.setPadding(new Insets(10));

        // Main layout
        BorderPane root = new BorderPane();
        root.setTop(filterBox);
        root.setCenter(tableView);

        Scene scene = new Scene(root, 500, 400);
        window.setScene(scene);
        window.showAndWait();
    }

}
