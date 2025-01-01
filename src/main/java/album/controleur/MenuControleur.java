package album.controleur;

import album.Album;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class MenuControleur {
    private Album album;

    @FXML
    private VBox pagesInputContainer; // Conteneur pour le champ de saisie du nb de pages
    @FXML
    private TextField pagesInput;
    @FXML
    private VBox nameInputContainer; // Conteneur pour le champ de saisie du nom d'album
    @FXML
    private TextField nameInput;

    //////////////////////////////////////////////////////////////////////

    public void newAlbum(int nbPages) {
        if (nbPages >= 4) {
            System.out.println("Creating a new album with "+nbPages+" pages");
            pagesInputContainer.setVisible(false); // Cache l'input
        } else {
            showAlert("Warning","Not enough pages to create a new album with "+nbPages+" pages");
        }
        // save old album
        // create new album
        album = new Album(nbPages);
    }

    @FXML
    public void save() {
        System.out.println("saving current album");
    }

    @FXML
    public void exit() {
        // if (not saved) {
        showAlert("Warning","L'album n'est pas sauvegardé, souhaitez-vous quittez ? \nLes modifications non sauvegardées ne seront pas enregistrées");
        // }
        System.out.println("exiting app");
    }

    @FXML
    private void handlePagesValidation() {
        String input = pagesInput.getText();
        try {
            // Conversion de l'entrée en nombre
            int number = Integer.parseInt(input);
            newAlbum(number);
        } catch (NumberFormatException e) {
            // Afficher l'alerte si l'input n'est pas un nombre
            showAlert("Erreur", "Veuillez entrer un nombre valide : ≥ à 4 pages.");
        }
    }

    @FXML
    private void handleNameValidation() {
        String input = nameInput.getText();
        album.setName(input);
    }

    @FXML
    private void name() {
        nameInputContainer.setVisible(true);
    }

    @FXML
    private void showPagesInputContainer() {
        pagesInputContainer.setVisible(true);
    }

    @FXML
    private void vignettes() {
        System.out.println("mode vignettes activé");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}