package album;

import album.modele.*;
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

        // Parent root = new Parent() {};
        BorderPane root = new BorderPane();

        // loader les FXML
        FXMLLoader menuLoader = new FXMLLoader(getClass().getResource("/MenuBar.fxml"));
        FXMLLoader popUpLoader = new FXMLLoader(getClass().getResource("/PopUp.fxml"));
        FXMLLoader ajoutPhotosLoader = new FXMLLoader(getClass().getResource("/AjoutPhotos.fxml"));
        FXMLLoader albumLoader = new FXMLLoader(getClass().getResource("/Album.fxml"));
        FXMLLoader navLoader = new FXMLLoader(getClass().getResource("/Navigation.fxml"));

        MainObservateur mainObs = new MainObservateur();

        PopUpObserve popUpObs = new PopUpObserve(mainObs);
        popUpLoader.setController(popUpObs);

        MenuObserve menuObs = new MenuObserve(mainObs, popUpObs);
        menuLoader.setController(menuObs);

        AjoutPhotosObserve ajoutPhotosObs = new AjoutPhotosObserve(mainObs);
        ajoutPhotosLoader.setController(ajoutPhotosObs);
        AlbumObserve albumObs = new AlbumObserve(mainObs);
        albumLoader.setController(albumObs);
        NavigationObserve navigationObs = new NavigationObserve(mainObs);
        navLoader.setController(navigationObs);

        MenuBar menu = menuLoader.load();
        StackPane popUp = popUpLoader.load();
        VBox ajout_photo = ajoutPhotosLoader.load();
        HBox center = albumLoader.load();
        VBox nav = navLoader.load();

        albumObs.initialize();
        mainObs.notifierObservateurs();

        root.setTop(menu);
        root.setRight(ajout_photo);
        root.setCenter(center);
        root.setBottom(nav);

        Scene scene = new Scene(root, 1000, 600);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Album Photo");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}
