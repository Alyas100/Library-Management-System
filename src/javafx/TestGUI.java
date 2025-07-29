package javafx;

import javafx.application.Application;
import javafx.stage.Stage;

public class TestGUI extends Application {
    @Override
    public void start(Stage primaryStage) {
        new MemberDashboardView(primaryStage, "TestUser").show();
    }

    public static void main(String[] args) {
        launch();
    }
}
