package album;

import java.util.ArrayList;

public class Album {
    private String name;
    private int totalPages;
    private int currentPage; // page de gauche actuelle
    private final ArrayList<Page> pages;

    public Album(String name, int maxPages) {
        this.name = name;
        this.currentPage = 0;
        this.totalPages = maxPages;
        this.pages = new ArrayList<>();
        for (int i = 0; i < maxPages; i++) {
            pages.add(new Page());
        }
    }
    public Album(int maxPages) {
        this.name = "Nouvel Album";
        this.pages = new ArrayList<>();
        this.currentPage = 0;
        this.totalPages = maxPages;
        for (int i = 0; i < maxPages; i++) {
            pages.add(new Page());
        }
    }

    // ALBUM NAME
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // CURRENT PAGE
    public int getCurrentPageNum() {
        return currentPage;
    }
    public void setCurrentPageNum(int currentPage) {
        this.currentPage = currentPage;
    }
    public void nextPage() {
        this.currentPage++;
    }
    public void previousPage() {
        this.currentPage--;
    }

    // TOTAL PAGES
    public int getTotalPages() {
        return totalPages;
    }
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    // PAGES
    public Page getPage(int index) {
        return pages.get(index);
    }
    public Page getCurrentLeftPage() {
        return pages.get(currentPage);
    }
    public Page getCurrentRightPage() {
        return pages.get(currentPage+1);
    }

    public void addDPages(int numPage) { // adding a double page from specified page
        Page page = new Page(); // page vide
        pages.add(numPage+2, page); // adds it at next left page
        pages.add(numPage+2, page);
        totalPages += 2;
    }
    public void removeDPages(int numPage) { // deletes a double page
        if (totalPages >= 4) { // only if there'll at least a DPage left
            pages.remove(numPage);
            pages.remove(numPage);
            totalPages -= 2;
        }
        else {
            System.out.println("Il ne reste pas assez de pages pour supprimer la double page courante.");
        }
    }

    public void save() {
        // créée ou modifie un fichier txt existant
        // ajoute les attribnuts de Album dans l'ordre (en ligne par ligne)
        // ajoute la liste des pages les unes à la suite des autres
        // une page = titre puis imagePath
    }

    public void load() {
        // accede au fichier txt corresp
        // créé une nnouvelle instance de Album
        // y ajoute les attribnuts de Album dans l'ordre
        // appelle réagir pour maj avec l'album qui vient d'être chargé
    }

}
