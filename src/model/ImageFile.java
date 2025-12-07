package model;

import java.nio.file.Path;

public class ImageFile {
    private final String name;

    public ImageFile(String path) {
        this.name = Path.of(path).getFileName().toString();
    }

    public String getName() {
        return name;
    }
}
