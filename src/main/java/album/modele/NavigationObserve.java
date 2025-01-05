package album.modele;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.text.Text;

import album.vues.Observateur;

public class NavigationObserve implements Observateur {
    @FXML
    private Text albumTitle;
    @FXML
    private Text numPage;
    @FXML
    private Text totalPages;

    private final MainObservateur mainObs;

    public NavigationObserve(MainObservateur mainObs) {
        this.mainObs = mainObs;
        mainObs.ajouterObservateur(this);
    }

    @FXML
    private void nextDPages() {
        ///System.out.println("next from page n°" + mainObs.getAlbum().getCurrentPageNum() + "/" + mainObs.getAlbum().getTotalPages());
        if (mainObs.getAlbum().getCurrentPageNum() < mainObs.getAlbum().getTotalPages() - 1) {
            mainObs.getAlbum().setCurrentPageNum(mainObs.getAlbum().getCurrentPageNum() + 2);
            mainObs.notifierObservateurs();
        }
    }

    @FXML
    private void previousDPages() {
        ///System.out.println("previous from page n°" + mainObs.getAlbum().getCurrentPageNum() + "/" + mainObs.getAlbum().getTotalPages());
        if (mainObs.getAlbum().getCurrentPageNum() >= 2) {
            mainObs.getAlbum().setCurrentPageNum(mainObs.getAlbum().getCurrentPageNum() - 2);
            mainObs.notifierObservateurs();
        }
    }

    @FXML
    public void setCurrentPage(int pageNum) {
        mainObs.getAlbum().setCurrentPageNum(pageNum + pageNum % 2);
        /// la page de gauche est la valeur set pour corresp et afficher la page voulue
        mainObs.notifierObservateurs();
    }

    @FXML
    public void addDPages() {
        mainObs.getAlbum().addDPages(mainObs.getAlbum().getCurrentPageNum());
        mainObs.notifierObservateurs();
    }
    @FXML
    public void supprDPages() {
        mainObs.getAlbum().removeDPages();
        mainObs.notifierObservateurs();
    }

    @Override
    public void reagir() {
        int numPageDroite = mainObs.getAlbum().getCurrentPageNum()+1 ;
        numPage.setText("Pages : "+mainObs.getAlbum().getCurrentPageNum()+" - " + numPageDroite);
        totalPages.setText("sur "+mainObs.getAlbum().getTotalPages()+" pages");
        albumTitle.setText("Album : \""+mainObs.getAlbum().getTitle()+"\"");
    }
}
