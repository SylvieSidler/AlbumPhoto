package album.modele;

import album.Album;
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
import java.net.URL;
import java.util.List;


public class AjoutPhotosObserve implements Observateur {

    private final MainObservateur mainObservateur;
    @FXML
    public Button loadPhotos;
    @FXML
    private TilePane galleryPane;

    public AjoutPhotosObserve(MainObservateur mainObs) {
        mainObservateur = mainObs;
        // pas de méthode reagir dans AjoutPhotosObserve donc pas besoin de ajouterObservateur(this);
    }

    @FXML
    public void addImages() {
        /// ouvre une fenetre de l'explorateur de fichier pour ajouter des images
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Ajouter des images");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        /// Permettre de sélectionner plusieurs fichiers et ajouter chacune
        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(galleryPane.getScene().getWindow());
        if (selectedFiles != null) {
            for (File file : selectedFiles) {
                addImageThumbnail(file);
                System.out.println(file.getName());
            }
        }
    }

    private void addImageThumbnail(File f) {
        Image image = new Image(f.toURI().toString(), 100, 100, true, true); /// Taille max de vignette : 100x100

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);

        /// menu affiché au clic droit pour ajouter l'image à droite ou gauche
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

        leftPage.setOnAction(e -> placePhotoOnPage(f,"left"));
        rightPage.setOnAction(e -> placePhotoOnPage(f,"right"));
        contextMenu.getItems().addAll(leftPage, rightPage);

        imageView.setOnMouseClicked(event -> { // au clic on affiche
            if (event.getButton() == MouseButton.SECONDARY) {
                contextMenu.show(imageView, event.getScreenX(), event.getScreenY());
            } else {
                contextMenu.hide();
            }
            System.out.println("Image cliquée : " + f.getName());
        });

        galleryPane.getChildren().add(imageView); /// Ajouter la vignette au panneau
    }

    @FXML
    public void placePhotoOnPage(File file, String pageSide) {
        String urlImage = file.getAbsolutePath();
        Album album = mainObservateur.getAlbum();
        System.out.println("Placer la photo \"" + file.getName() + "\" sur la page " + pageSide + " de l'album \"" + album.getName() +"\".");
        try {
            if (pageSide.equals("left")) {
                album.getPage(album.getCurrentPageNum()).setUrl(file.getAbsolutePath());
            } else if (pageSide.equals("right")) {
                album.getPage(album.getCurrentPageNum()+1).setUrl(file.getAbsolutePath());
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }

        /// màj de l'affichage
        mainObservateur.notifierObservateurs();
    }

    @Override
    public void reagir(){
        /// System.out.println("Placer la photo sur la page");
    }

}


