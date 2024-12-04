package album.controleur;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class MenuControleur {

    @FXML
    private VBox inputContainer; // Conteneur pour le champ de saisie
    @FXML
    private TextField numberInput; // Champ de saisie

    //////////////////////////////////////////////////////////////////////

    @FXML
    public void newAlbum(int nbPages) {
        if (nbPages > 4) {
            System.out.println("Creating a new album with "+nbPages+" pages");
        } else {
            showAlert("Erreur","Not enough pages to create a new album with "+nbPages+" pages");
        }
    }

    @FXML
    public void save() {
        System.out.println("saving current album");
    }

    @FXML
    public void exit() {
        System.out.println("exiting app");
    }

    @FXML
    private void showInputField() {
        inputContainer.setVisible(true); // Afficher le conteneur
    }

    @FXML
    private void handleButtonAction() {
        String input = numberInput.getText();

        try {
            // Conversion de l'entrée en nombre
            int number = Integer.parseInt(input);

            // Appeler une fonction avec le nombre comme paramètre
            newAlbum(number);

        } catch (NumberFormatException e) {
            // Afficher une alerte en cas de saisie invalide
            showAlert("Erreur", "Veuillez entrer un nombre valide.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}