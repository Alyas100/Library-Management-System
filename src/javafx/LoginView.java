package javafx;

import app.LoginManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import library.User;

public class LoginView extends Application {

    // temp
    private LoginManager loginManager = new LoginManager();



    @Override
    public void start(Stage stage) {
        Label titleLabel = new Label("🔐Login");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginButton = new Button("Login");
        Label messageLabel = new Label();

        // button action
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            User user = loginManager.login(username, password);


            // Dummy credentials for testing
            if (user != null) {
                messageLabel.setText("✅ Login successful! Welcome, " + user.getName());

            }
            if (user.getRole().equals("member")) {
                new MemberDashboardView(stage, username).show();
            } else if (user.getRole().equals("admin")) {
                new AdminDashboardView(stage, username).show();
            }
            else {
                messageLabel.setText("❌ Invalid credentials.");
            }

        });

        // 📦 Layout
        VBox layout = new VBox(10); // 10px spacing
        layout.getChildren().addAll(titleLabel, usernameField, passwordField, loginButton, messageLabel);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        // scene setup
        Scene scene = new Scene(layout, 300, 200);
        stage.setScene(scene);
        stage.setTitle("Login Page");
        stage.show();

    }

    public static void main(String[] args) {
        launch(); // required to launch JavaFX
    }
}
