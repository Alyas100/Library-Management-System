package javafx;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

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

        // TODO: Add action handlers for each button later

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
}
