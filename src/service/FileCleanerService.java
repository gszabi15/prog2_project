package service;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class FileCleanerService {

    public FileCleanerService() {}

    public void deleteHtmlFiles(String root) {

        try (Stream<Path> paths = Files.walk(Path.of(root))) {

            paths.filter(p -> p.toString().endsWith(".html"))
                    .forEach(p -> {
                        try {
                            Files.delete(p);
                            System.out.println("Deleted: " + p);
                        } catch (IOException e) {
                            System.out.println("Error while deleting: " + p + " [" + e.getMessage() + "]");
                        }
                    });

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
