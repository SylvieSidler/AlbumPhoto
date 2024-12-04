package album;

import album.controleur.MenuControleur;
import javafx.application.Application;

import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;

import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        URL fxmlURL = getClass().getResource("/MenuBar.fxml");
        if (fxmlURL == null) {
            System.err.println("Could not find : MenuBar.fxml");
            System.exit(1);
        }
        Parent root = FXMLLoader.load(fxmlURL);

        BorderPane borderPane = new BorderPane();

        HBox bottom = new HBox();
        TilePane ajout_photo = new TilePane();

        borderPane.setRight(ajout_photo);
        borderPane.setBottom(bottom);

        Scene scene = new Scene(root, 800, 600);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Album Photo");
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch();
    }

}
