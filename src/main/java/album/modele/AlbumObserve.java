package album.modele;

import album.Album;
import album.vues.Observateur;
import javafx.fxml.FXML;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.input.KeyCode;
import javafx.scene.control.TextField;

import java.io.File;
import java.net.MalformedURLException;

public class AlbumObserve implements Observateur {

    private final MainObservateur mainObs;
    @FXML
    private Text titleLeft;
    @FXML
    private Text titleRight;
    @FXML
    private ImageView imageRight;
    @FXML
    private ImageView imageLeft;
    @FXML
    private VBox leftPage;
    @FXML
    private VBox rightPage;

    public AlbumObserve(MainObservateur mainObs) {
        this.mainObs = mainObs;
        this.mainObs.ajouterObservateur(this);
    }

    public void initialize() {
        titleLeft.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Double-clic détecté
                switchToTextFieldLeft();
            }
        });
        titleRight.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Double-clic détecté
                switchToTextFieldRight();
            }
        });
    }

    private void switchToTextFieldLeft() {
        // Créer un TextField avec le texte actuel
        TextField textField = new TextField(titleLeft.getText());
        // Ajouter le TextField au VBox
        leftPage.getChildren().clear();
        leftPage.getChildren().add(textField);
        leftPage.getChildren().add(imageLeft);
        // Gérer la validation (par exemple, appui sur Entrée)
        textField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) { // Appui sur Entrée
                mainObs.getAlbum().getCurrentLeftPage().setTitle(textField.getText());
                leftPage.getChildren().clear();
                leftPage.getChildren().add(titleLeft);
                leftPage.getChildren().add(imageLeft);
                mainObs.notifierObservateurs();
            }
        });
        // Donner immédiatement le focus au TextField
        textField.requestFocus();
        mainObs.notifierObservateurs();
    }

    private void switchToTextFieldRight() {
        // Créer un TextField avec le texte actuel
        TextField textField = new TextField(titleRight.getText());
        // Ajouter le TextField au VBox
        rightPage.getChildren().clear();
        rightPage.getChildren().add(textField);
        rightPage.getChildren().add(imageRight);
        // Gérer la validation (par exemple, appui sur Entrée)
        textField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) { // Appui sur Entrée
                mainObs.getAlbum().getCurrentRightPage().setTitle(textField.getText());
                rightPage.getChildren().clear();
                rightPage.getChildren().add(titleRight);
                rightPage.getChildren().add(imageRight);
                mainObs.notifierObservateurs();
            }
        });
        // Donner immédiatement le focus au TextField
        textField.requestFocus();
        mainObs.notifierObservateurs();
    }

    public void setTitle(String title, String side) {
        if (side.equals("left")) {
            titleLeft.setText(title);
        } else if (side.equals("right")) {
            titleRight.setText(title);
        } else {
            System.err.println("Unknown side: " + side);
        }
    }

    public void setImage(String imageUrl, String side) throws MalformedURLException {
        File file = new File(imageUrl);
        String localUrl = file.toURI().toURL().toString();
        Image image = new Image(localUrl, 900, 900, true, true);
        if (side.equals("left")) {
            imageLeft.setImage(image);
        } else if (side.equals("right")) {
            imageRight.setImage(image);
        } else {
            System.err.println("Unknown side: " + side);
        }
    }

    @Override
    public void reagir() {
        if (mainObs.getAlbum().getTotalPages() > mainObs.getAlbum().getPages().size()) {
            System.out.println("Reagir");
            mainObs.getAlbum().setTotalPages(mainObs.getAlbum().getPages().size());
        }
        // récupérer l'état actuel de l'album
        Album album = mainObs.getAlbum();
        String titleLeft = album.getPage(album.getCurrentPageNum()).getTitle();
        String titleRight = album.getPage(album.getCurrentPageNum()+1).getTitle();
        setTitle(titleLeft, "left");
        setTitle(titleRight, "right");

        // modifier les titres et images des pages
        String urlLeft = album.getPage(album.getCurrentPageNum()).getUrl();
        String urlRight = album.getPage(album.getCurrentPageNum()+1).getUrl();
        try {
            setImage(urlLeft, "left");
            setImage(urlRight, "right");
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

}
