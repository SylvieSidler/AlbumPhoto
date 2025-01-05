package album;

import java.util.ArrayList;

public class Album {
    private String title;
    private int totalPages;
    private int currentPage; // page de gauche actuelle
    private final ArrayList<Page> pages;

    public Album(String name, int maxPages) {
        this.title = name;
        this.currentPage = 1;
        this.totalPages = maxPages;
        this.pages = new ArrayList<>();
        for (int i = 0; i < maxPages; i++) {
            pages.add(new Page());
        }
    }
    public Album(int maxPages) {
        this.title = "Nouvel Album";
        this.pages = new ArrayList<>();
        this.currentPage = 1;
        this.totalPages = maxPages;
        for (int i = 0; i < maxPages; i++) {
            pages.add(new Page());
        }
    }

    // ALBUM NAME
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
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
    public ArrayList<Page> getPages() { return pages; }
    public int getTotalPages() {
        return totalPages;
    }
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    // PAGES
    public Page getPage(int index) {
        return pages.get(index-1);
    }
    public Page getCurrentLeftPage() {
        return pages.get(currentPage-1);
    }
    public Page getCurrentRightPage() {
        return pages.get(currentPage);
    }

    public void addDPages(int numPage) { // adding a double page from specified page
        Page page = new Page(); // page vide
        if (numPage == totalPages-1) { //gauche de dernière DP
            pages.add(numPage+1, page); // adds it at next left page
            pages.add(numPage+1, page);
        } else {
            pages.add(numPage + 2, page); // adds it at next left page
            pages.add(numPage + 2, page);
        }
        totalPages += 2;
    }

    public void removeDPages() { // deletes a double page only if there'll at least a DPage left
        System.out.println("avant : \n"+totalPages);
        System.out.println(currentPage+"\naprès :");
        if (totalPages >= 4 && currentPage +1 <= totalPages) { // it's not the last DP to remove
            pages.remove(currentPage);
            pages.remove(currentPage-1);
            totalPages -= 2;
            if (currentPage+1 == totalPages) { // it's the last DP
                System.out.println("done ?!");
                this.currentPage = currentPage-2;
            }
        } else {
            System.out.println("Il ne reste pas assez de pages pour supprimer la double page courante.");
        }
        System.out.println(totalPages);
        System.out.println(currentPage);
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
