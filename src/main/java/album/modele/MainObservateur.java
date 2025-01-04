package album.modele;

import album.Album;
import album.vues.Observateur;
import javafx.scene.control.Alert;

import java.util.ArrayList;

public class MainObservateur {
    private ArrayList<Observateur> obs = new ArrayList<>();
    private static Album album;
    private static MainObservateur instance;

    public MainObservateur() {
        instance = this;
        album = new Album(4);
    }

    public Album getAlbum() {
        return album;
    }
    public void setNewAlbum(int nbPages) {
        album.save();
        album = new Album(nbPages);
    }

    public static MainObservateur getInstance() {
        if (instance == null) {
            instance = new MainObservateur();
        }
        return instance;
    }

    public void ajouterObservateur(Observateur obs) {
        this.obs.add(obs);
    }

    public void notifierObservateurs() {
        for (Observateur ob : obs ) {
            ob.reagir();
        }
    }

    protected Alert showAlert(String type, String title, String message) {
        Alert alert ;
        if (type.equals("CONFIRMATION")) {
            alert = new Alert(Alert.AlertType.CONFIRMATION);
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
        }
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
        return alert;
    }

}
