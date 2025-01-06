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

public class MenuObserve implements Observateur {

    private boolean saved=false;
    private final MainObservateur mainObs;
    private final PopUpObserve popUpController;

    public MenuObserve(MainObservateur mainObs, PopUpObserve popUpController) {
        this.mainObs = mainObs;
        this.popUpController = popUpController;
    }

    //////////////////////////////////////////////////////////////////////

    @FXML
    public void save() {
        mainObs.getAlbum().save();
        saved=true;
    }

    @FXML
    public void load() {
        showPopUp("load");
    }

    @FXML
    public void exit() {
        if (!saved) {
            Alert alert = mainObs.showAlert("CONFIRMATION", "L'album n'est pas sauvegardé","Souhaitez-vous toujours quitter ? \nLes modifications non sauvegardées ne seront pas enregistrées.");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) { Platform.exit(); }
        }
        else { Platform.exit(); }
    }

    private void showPopUp(String version) {
        try {
            // Charger le fichier FXML de la PopUp
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/PopUp.fxml"));
            loader.setController(popUpController);
            Parent popUpRoot = loader.load();

            // Créer une nouvelle fenêtre pour la Pop-Up
            Stage popUpStage = new Stage();
            popUpStage.initModality(Modality.APPLICATION_MODAL); // Fenêtre modale
            popUpStage.setTitle("Pop-Up");
            popUpStage.setScene(new Scene(popUpRoot));

            switch (version) {
                case "name" -> popUpController.showNameInputContainer();
                case "pages" -> popUpController.showPagesInputContainer();
                case "load" -> popUpController.showLoadInputContainer();
            }
            popUpStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void showNameInputContainer() {
        showPopUp("name");
    }

    @FXML
    public void showPagesInputContainer() {
        showPopUp("pages");
    }

    @FXML
    public void vignettes() {
        System.out.println("mode vignettes activé");
    }

    @Override
    public void reagir() {
        saved=false;
    }

}