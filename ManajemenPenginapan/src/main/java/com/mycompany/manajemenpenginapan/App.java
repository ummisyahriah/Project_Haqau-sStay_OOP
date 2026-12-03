package com.mycompany.manajemenpenginapan;
import com.mycompany.manajemenpenginapan.config.databaseConnection;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        scene = new Scene(loadFXML("loginView"));

        stage.setScene(scene);
        stage.setTitle("Haqau's Stay - Dashboard");

        // Membuka aplikasi dalam kondisi layar maksimal
        stage.setMaximized(true);

        databaseConnection.getConnection();

        stage.show();
}


    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(
        App.class.getResource("/fxml/" + fxml + ".fxml")
        );
    return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}