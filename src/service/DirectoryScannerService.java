package service;

import model.*;

import java.io.IOException;
import java.nio.file.*;
import java.util.Arrays;

public class DirectoryScannerService {

    private static final String[] IMAGE_EXTENSIONS =
            { ".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp" };

    public DirectoryScannerService() {}

    public IndexFile scanDirectory(String path, IndexFile parent) {

        IndexFile dir;

        // homePage
        if (parent == null) {
            dir = new IndexFile(path, true);
        } else {
            dir = new IndexFile(path, false);
        }

        // load files
        try (DirectoryStream<Path> files = Files.newDirectoryStream(Path.of(path))) {
            for (Path f : files) {
                if (Files.isRegularFile(f)) {

                    String ext = getExtension(f.getFileName().toString()).toLowerCase();

                    if (Arrays.asList(IMAGE_EXTENSIONS).contains(ext)) {
                        dir.addImages(new ImageFile(f.toString()));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading files: " + e.getMessage());
        }

        // subdirectories walk
        try (DirectoryStream<Path> subdirs = Files.newDirectoryStream(Path.of(path))) {
            for (Path sd : subdirs) {
                if (Files.isDirectory(sd)) {
                    IndexFile child = scanDirectory(sd.toString(), dir);
                    dir.getSubdirectories().add(child);
                    System.out.println("Loaded: " + sd);
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading directories: " + e.getMessage());
        }

        return dir;
    }

    private String getExtension(String fileName) {
        int idx = fileName.lastIndexOf('.');
        return (idx != -1) ? fileName.substring(idx) : "";
    }
}
