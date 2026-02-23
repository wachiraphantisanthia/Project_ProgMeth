package app;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage stage;

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("FitQuest - Exercise Game");
    }

    public static void showMenu() {
        Scene scene = new Scene(new GameScene().menu(), 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    public static void showGame() {
        Scene scene = new Scene(new GameScene().game(), 800, 600);
        stage.setScene(scene);
    }
}