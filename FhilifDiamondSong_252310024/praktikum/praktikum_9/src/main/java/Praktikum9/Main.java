package Praktikum9;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Memuat file desain dari folder src/main/resources/Praktikum9/tampilan.fxml
        Parent root = FXMLLoader.load(getClass().getResource("/Praktikum9/tampilan.fxml"));

        Scene scene = new Scene(root);
        primaryStage.setTitle("Aplikasi Praktikum 9");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}