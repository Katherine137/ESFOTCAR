package Interfaz;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Ventana extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("ESFOTCAR.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("ESFOTCAR");
        stage.setScene(scene);
        stage.show();
    }
}