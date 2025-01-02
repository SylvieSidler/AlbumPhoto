package album.modele;

import album.vues.Observateur;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class MenuObservateur implements Observateur {
    private boolean saved=false;

    //////////////////////////////////////////////////////////////////////

    @FXML
    public void save() {
        System.out.println("saving current album");
        saved=true;
        // album.save();
    }

    @FXML
    public void exit() {
        if (!saved) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("L'album n'est pas sauvegardé");
            alert.setContentText("Souhaitez-vous toujours quitter ? \nLes modifications non sauvegardées ne seront pas enregistrées.");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                Platform.exit();
            }
        } else {
            Platform.exit();
        }
    }

    private void showPopUp(String version) {
        try {
            // Charger le fichier FXML de la PopUp
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/PopUp.fxml"));
            Parent popUpRoot = loader.load();

            // Obtenir le contrôleur de la PopUp pour passer des données si nécessaire
            PopUpObservateur popUpController = loader.getController();

            // Créer une nouvelle fenêtre pour la Pop-Up
            Stage popUpStage = new Stage();
            popUpStage.initModality(Modality.APPLICATION_MODAL); // Fenêtre modale
            popUpStage.setTitle("Pop-Up");
            popUpStage.setScene(new Scene(popUpRoot));

            if (version.equals("name")) {
                popUpController.showNameInputContainer();
            } else if (version.equals("pages")) {
                popUpController.showPagesInputContainer();
            }

            popUpStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void showNameInputContainer() {
        showPopUp("name");
    }

    @FXML
    protected void showPagesInputContainer() {
        showPopUp("pages");
    }

    @FXML
    private void vignettes() {
        System.out.println("mode vignettes activé");
    }

    @Override
    public void reagir() {
        saved=false;
    }

}