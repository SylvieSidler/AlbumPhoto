package album.modele;

import album.vues.Observateur;
import javafx.fxml.FXML;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.TilePane;
import javafx.stage.FileChooser;
import javafx.scene.control.Button;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.List;


public class AjoutPhotosObservateur implements Observateur {
    @FXML
    public Button loadPhotos;
    @FXML
    private TilePane galleryPane;

    @FXML
    private void addImages() {
        // ouvre une fenetre de l'explorateur de fichier pour ajouter des images
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Ajouter des images");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        // Permettre de sélectionner plusieurs fichiers et ajouter chacune
        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(galleryPane.getScene().getWindow());
        if (selectedFiles != null) {
            for (File file : selectedFiles) {
                addImageThumbnail(file);
            }
        }
    }

    private void addImageThumbnail(File file) {
        Image image = new Image(file.toURI().toString(), 100, 100, true, true); // Taille max de vignette : 100x100

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);

        // menu affiché au clic droit pour ajouter l'image à droite ou gauche
        ContextMenu contextMenu = new ContextMenu();
        MenuItem leftPage = new MenuItem("Ajouter à la page de gauche");
        MenuItem rightPage = new MenuItem("Ajouter à la page de droite");

        URL urlLeft = getClass().getResource("/images/left.png");
        assert urlLeft != null;
        Image leftArrow = new Image(urlLeft.toString(), 25, 25, true, true);
        leftPage.setGraphic(new ImageView(leftArrow));
        URL urlRight = getClass().getResource("/images/right.png");
        assert urlRight != null;
        Image rightArrow = new Image(urlRight.toString(), 25, 25, true, true);
        rightPage.setGraphic(new ImageView(rightArrow));

        leftPage.setOnAction(e -> placePhotoOnPage(file,"left"));
        rightPage.setOnAction(e -> placePhotoOnPage(file,"right"));
        contextMenu.getItems().addAll(leftPage, rightPage);

        imageView.setOnMouseClicked(event -> { // au clic on affiche
            if (event.getButton() == MouseButton.SECONDARY) {
                contextMenu.show(imageView, event.getScreenX(), event.getScreenY());
            } else {
                contextMenu.hide();
            }
            System.out.println("Image cliquée : " + file.getName());
        });

        galleryPane.getChildren().add(imageView); // Ajouter la vignette au panneau
    }

    @FXML
    private void placePhotoOnPage(File file, String pageSide) {
        // Logique pour placer l'image sur la page de gauche ou de droite
        System.out.println("Placer la photo " + file.getName() + " sur la page " + pageSide);
        // Implémentez ici l'ajout réel sur la page centrale
        reagir();
    }

    @Override
    public void reagir(){
        // System.out.println("Placer la photo sur la page");
    }

}


