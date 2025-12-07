package model;


import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class IndexFile {

    private final String path;
    private final String name;
    private final boolean homePage;

    private final List<IndexFile> subdirectories = new ArrayList<>();
    private List<ImageFile> images = new ArrayList<>();

    public IndexFile(String path, boolean homePage) {
        this.path = path;
        this.name = Path.of(path).getFileName().toString();
        this.homePage = homePage;
    }


    public String getPath() {
        return path;
    }

    public String getName() {
        return name;
    }

    public boolean isHomePage() {
        return homePage;
    }

    public List<IndexFile> getSubdirectories() {
        return subdirectories;
    }

    public List<ImageFile> getImages() {
        return images;
    }

    public void setImages(List<ImageFile> images) {
        this.images = images;
    }

    public void addImages(ImageFile image) {
        this.images.add(image);
    }
}
