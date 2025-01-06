package album;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Album {
    private String title;
    private int totalPages;
    private int currentPage; // page de gauche actuelle
    private final ArrayList<Page> pages;

    public Album(String name, int maxPages) {
        this.title = name;
        this.totalPages = maxPages;
        this.currentPage = 1;
        this.pages = new ArrayList<>();
        // les pages sont ensuite ajoutées par load()
    }
    public Album(int maxPages) {
        this.title = "Nouvel Album";
        this.totalPages = maxPages;
        this.pages = new ArrayList<>();
        this.currentPage = 1;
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
        System.out.println("page: " + currentPage + " indice demandé: " + index + " / total: " + totalPages + " pages.size: " + pages.size());
        if (index < 0 || index > pages.size()) {
            return null;
        }
        return pages.get(index-1);
    }
    public Page getCurrentLeftPage() {
        return pages.get(currentPage-1);
    }
    public Page getCurrentRightPage() {
        return pages.get(currentPage);
    }

    public void addDPages(int numPage) { // adding a double page from specified page
        Page pageL = new Page(); // page vide
        Page pageR = new Page(); // page vide
        pages.add(numPage + 1, pageR); // adds it at next left page
        pages.add(numPage + 1, pageL);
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

    public void addPage(Page page) {
        pages.add(page);
        totalPages += 1;
    }

    public void save() {
        // créée ou modifie un fichier txt existant
        // ajoute les attribnuts de Album dans l'ordre (en ligne par ligne)
        // ajoute la liste des pages les unes à la suite des autres
        // une page = titre puis imagePath
        String path = title +".txt";
        /// Écriture dans le fichier
        try {
            File file = new File("src/main/resources/" + path);
            if (!file.exists()) {
                /// Créer les répertoires et le fichier si besoin
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            /// Écrire dans le fichier
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(totalPages + "\n");
                writer.write(currentPage + "\n");
                for (Page page : pages) {
                    writer.write(page.getTitle() + "\n");
                    writer.write(page.getUrl()+ "\n");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public Album load(String albumName) {
        // Appeler notifierObservateurs là où cette méthode est appelée
        Album newAlbum;
        URL resource = Album.class.getResource("/" + albumName + ".txt");
        File file = null;
        try {
            if (resource == null) {
                return null;
            }
            file = new File(resource.toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        if (file == null || !file.exists()) {
            return null; // Le fichier n'existe pas
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {

            // Lire le nombre maximum de pages
            String line = reader.readLine();
            if (line == null) {
                return null;
            } // Fichier vide ou invalide
            int maxPages = Integer.parseInt(line);

            // Créer une nouvelle instance de l'album
            newAlbum = new Album(albumName, maxPages);

            // Lire le numéro de page actuel
            line = reader.readLine();
            if (line == null) {
                return null;
            }// Fichier mal formé
            int currentPage = Integer.parseInt(line);
            newAlbum.setCurrentPageNum(currentPage);

            // Lire les pages (titre + URL)
            while ((line = reader.readLine()) != null) {
                // Créer et ajouter la page à l'album
                Page page = new Page();
                page.setTitle(line);
                // Lire l'URL de la page (ligne suivante)
                String url = reader.readLine();
                if (url == null) {
                    return null;
                }// Fichier mal formé
                page.setUrl(url);
                newAlbum.addPage(page);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null; // Gestion des erreurs d'entrée/sortie
        }
        if (newAlbum.getTotalPages() < newAlbum.getPages().size()) {
            newAlbum.setTotalPages(newAlbum.getPages().size());
            System.out.println(newAlbum.getCurrentPageNum());
        }
        System.out.println(newAlbum.getPages().size());
        System.out.println(newAlbum.getTotalPages());
        return newAlbum;
    }


}
