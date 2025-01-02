package album;

import javafx.application.Application;

import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.*;

import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // recupérer les FXML
        URL mainFXML = getClass().getResource("/Main.fxml");
        if (mainFXML == null) {
            System.err.println("Could not find : Main.fxml");
            System.exit(1);
        }
        URL menuFXML = getClass().getResource("/MenuBar.fxml");
        if (menuFXML == null) {
            System.err.println("Could not find : MenuBar.fxml");
            System.exit(1);
        }
        URL popUpFXML = getClass().getResource("/PopUp.fxml");
        if (popUpFXML == null) {
            System.err.println("Could not find : PopUp.fxml");
            System.exit(1);
        }
        URL ajoutPhotosFXML = getClass().getResource("/AjoutPhotos.fxml");
        if (ajoutPhotosFXML == null) {
            System.err.println("Could not find : AjoutPhotos.fxml");
            System.exit(1);
        }

        // Parent root = new Parent() {};
        BorderPane root = FXMLLoader.load(mainFXML); // <BorderPane xmlns="http://javafx.com/javafx/17.0.12" xmlns:fx="http://javafx.com/fxml/1" fx:controller="album.controleur.MenuControleur">

        MenuBar menu = FXMLLoader.load(menuFXML);
        StackPane popUp = FXMLLoader.load(popUpFXML);
        VBox ajout_photo = FXMLLoader.load(ajoutPhotosFXML);

        HBox bottom = new HBox();
        HBox center = new HBox();

        root.setTop(menu);
        root.setRight(ajout_photo);

        // root.setBottom(bottom);
        // root.setCenter(center);

        Scene scene = new Scene(root, 800, 600);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Album Photo");
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch();
    }

}
