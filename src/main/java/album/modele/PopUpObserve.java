package album.modele;

import album.Main;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class PopUpObserve implements album.vues.Observateur{

    private final MainObservateur mainObs;

    @FXML
    private VBox pagesInputContainer; // Conteneur pour le champ de saisie du nb de pages
    @FXML
    private TextField pagesInput;
    @FXML
    private VBox nameInputContainer; // Conteneur pour le champ de saisie du nom d'album
    @FXML
    private TextField nameInput;
    @FXML
    private Button validerPages;
    @FXML
    private Button validerName;

    //////////////////////////////////////////////////////////////////////

    public PopUpObserve(MainObservateur mainObs) {
        this.mainObs = mainObs;
    }

    @FXML
    public void handlePagesValidation() {
        String input = pagesInput.getText();
        try {
            // Conversion de l'entrée en nombre
            int number = Integer.parseInt(input);
            newAlbum(number);
        } catch (NumberFormatException e) {
            // Afficher l'alerte si l'input n'est pas un nombre
            mainObs.showAlert("Erreur","Impossible de créer l'album", "Veuillez entrer un nombre valide : ≥ à 4 pages.");
        }
    }

    private void newAlbum(int nbPages) {
        if (nbPages >= 4) {
            System.out.println("Creating a new album with "+nbPages+" pages");
            pagesInputContainer.setVisible(false);
            nameInputContainer.setManaged(false);
            Stage stage = (Stage) validerPages.getScene().getWindow();
            stage.close();
        } else {
            mainObs.showAlert("Warning","Impossible de créer l'album","Not enough pages to create a new album with "+nbPages+" pages");
        }
        mainObs.setNewAlbum(nbPages); // saves old album & creates new one
        System.out.println("new album created");
    }


    @FXML
    public void handleNameValidation() {
        String input = nameInput.getText();
        try {
            mainObs.getAlbum().setName(input);
        } catch (NullPointerException e) {
            // Afficher l'alerte si l'input n'est pas un nombre
            mainObs.showAlert("Error", "Impossible de renommer l'album","Veuillez d'abord créer un album photo.");
        }
        nameInputContainer.setVisible(false);
        nameInputContainer.setManaged(false);
        Stage stage = (Stage) validerName.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void showNameInputContainer() {
        nameInputContainer.setManaged(true);
        nameInputContainer.setVisible(true);
        for (Node o : nameInputContainer.getChildren() ) {
            o.setVisible(true);
        }
    }

    @FXML
    public void showPagesInputContainer() {
        pagesInputContainer.setManaged(true);
        pagesInputContainer.setVisible(true);
        for (Node o : pagesInputContainer.getChildren() ) {
            o.setVisible(true);
        }
    }

    public void reagir() {}

}