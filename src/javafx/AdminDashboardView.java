package javafx;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminDashboardView {

    private final Stage stage;
    private final String username;

    public AdminDashboardView(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public void show() {

        // Title label
        Label titleLabel = new Label("Admin Panel: " + username);
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Admin buttons
        Button addBookBtn = new Button("Add Book");
        Button manageBooksBtn = new Button("Manage Books");
        Button manageMembersBtn = new Button("Manage Members");
        Button viewReportsBtn = new Button("View Reports");
        Button logoutBtn = new Button("Logout");

        // TODO: Add button actions later

        // Layout
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");

        FlowPane buttonLayout = new FlowPane(10, 10);
        buttonLayout.getChildren().addAll(addBookBtn, manageBooksBtn, manageMembersBtn, viewReportsBtn, logoutBtn);
        buttonLayout.setStyle("-fx-alignment: center;");

        root.getChildren().addAll(titleLabel, buttonLayout);

        Scene scene = new Scene(root, 450, 250);
        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}
