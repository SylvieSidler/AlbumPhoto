package album;

public class Page {
    private String title;
    private String imagePath; // file.getAbsolutePath()


    public Page() {
        this.title = "titre";
        this.imagePath = "@images/fireworks.png";
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getUrl() {
        return imagePath;
    }
    public void setUrl(String url) {
        this.imagePath = url;
    }

}
