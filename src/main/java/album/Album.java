package album;

import java.util.ArrayList;

public class Album {
    private String name;
    private final ArrayList<Page> pages;
    private int currentPage;
    private int totalPages;

    public Album(String name, int maxPages) {
        this.name = name;
        this.pages = new ArrayList<>();
        this.currentPage = 0;
        this.totalPages = maxPages;
    }
    public Album(int maxPages) {
        this.name = "Nouvel Album";
        this.pages = new ArrayList<>();
        this.currentPage = 0;
        this.totalPages = maxPages;
    }

    // ALBUM NAME
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // CURRENT PAGE
    public int getCurrentPage() {
        return currentPage;
    }
    public void setCurrentPage(int currentPage) {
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
    public void addDPages() { // adds a double page
        Page page = new Page(); // page vide
        pages.add(page); // adds it to the end
        totalPages++;
        pages.add(page);
        totalPages++;
    }
    public void removeDPages() { // deletes a double page
        if (totalPages>=4) {
            pages.remove(totalPages - 1);
            totalPages--;
            pages.remove(totalPages - 1);
            totalPages--;
        }
        else {
            System.out.println("IL ne reste pas assez de pages pour supprimer 2 pages.");
        }
    }

    public void save() {
    }

    public Album replace(int nbPages) {
        save();
        return new Album(nbPages);
    }
}
