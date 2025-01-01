package album;

public class Page {
    private String title;
    private String urlImage;


    public Page() {
        this.title = "titre";
        this.urlImage = "@../resources/images/fireworks.png";
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getUrl() {
        return urlImage;
    }
    public void setUrl(String url) {
        this.urlImage = url;
    }

}
