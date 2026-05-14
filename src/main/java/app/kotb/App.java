package app.kotb;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Stage stage;
    private static Scene scene;
    private static boolean darkMode = false;

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        setRoot("primary");
        stage.setTitle("Kotb Chat");
        stage.show();
    }

    public static void setRoot(String fxml) throws Exception {
        Parent root = FXMLLoader.load(App.class.getResource(fxml + ".fxml"));
        scene = new Scene(root, 800, 500);

        if(darkMode) {
            root.getStyleClass().add("dark");
        }

        scene.getStylesheets().add(App.class.getResource("style.css").toExternalForm());
        stage.setScene(scene);
    }

    public static void toggleDarkMode() {
        darkMode = !darkMode;
        Parent root = scene.getRoot();
        if(darkMode) {
            if(!root.getStyleClass().contains("dark")) root.getStyleClass().add("dark");
        } else {
            root.getStyleClass().remove("dark");
        }
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    public static void main(String[] args) {
        launch();
    }
}
