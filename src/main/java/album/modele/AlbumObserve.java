package album.modele;

import album.Album;
import album.vues.Observateur;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.net.MalformedURLException;

public class AlbumObserve implements Observateur {

    private final MainObservateur mainObservateur;
    @FXML
    private Label titleLeft;
    @FXML
    private Label titleRight;
    @FXML
    private ImageView imageRight;
    @FXML
    private ImageView imageLeft;

    public AlbumObserve(MainObservateur mainObs) {
        mainObservateur = mainObs;
        mainObservateur.ajouterObservateur(this);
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
        // récupérer l'état actuel de l'album
        Album album = mainObservateur.getAlbum();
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
