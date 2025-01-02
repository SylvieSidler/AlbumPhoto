package album.modele;

import album.Album;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class MainObservateur {
    private static Album album;
    private static MainObservateur instance;

    public Album getAlbum() {
        return album;
    }
    public void setNewAlbum(int nbPages) {
        album.save();
        album = new Album(nbPages);
    }

    public static MainObservateur getInstance() {
        if (instance == null) {
            FXMLLoader loader = new FXMLLoader(MainObservateur.class.getResource("/Main.fxml"));
            try {
                loader.load(); // Charge le FXML
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            instance = loader.getController();
        }
        return instance;
    }


}
