package service;

import model.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class HtmlGeneratorService {

    private String mainDirPath;

    public HtmlGeneratorService() {}

    public void generateHtml(IndexFile dir) {

        if (dir.isHomePage()) {
            mainDirPath = dir.getPath();
        }

        // generating index.html
        Path indexPath = Path.of(dir.getPath(), "index.html");
        writeFile(indexPath, buildIndexPage(dir));

        // generating image html
        List<ImageFile> images = dir.getImages();
        for (int i = 0; i < images.size(); i++) {
            Path filePath = Path.of(dir.getPath(), images.get(i).getName() + ".html");
            writeFile(filePath, buildImagePage(dir, i));
        }

        // generating subdirectories
        for (IndexFile sub : dir.getSubdirectories()) {
            generateHtml(sub);
        }
    }

    private void writeFile(Path path, String content) {
        try {
            Files.writeString(path, content,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Error: " + path + " - " + e.getMessage());
        }
    }

    private String buildIndexPage(IndexFile dir) {

        StringBuilder sb = new StringBuilder();

        Path homePath = Path.of(mainDirPath, "index.html");
        Path currentPath = Path.of(dir.getPath());
        Path relativeHome = currentPath.relativize(homePath);
        String homePage = relativeHome.toString().replace("\\", "/");

        sb.append("<html><head><meta charset='UTF-8'>");
        sb.append("<title>").append(dir.getName()).append("</title>");
        sb.append("</head><body>");

        sb.append("<h1><a href='").append(homePage).append("'>Home Page</a></h1><hr>");

        // Directories
        sb.append("<h2>Directories:</h2><ul style='list-style-type: none;'>");

        if (!dir.isHomePage()) {
            sb.append("<li>&bull; <a href='../index.html'><<</a></li>");
        }

        for (IndexFile sub : dir.getSubdirectories()) {
            sb.append("<li>&bull; <a href='./")
                    .append(sub.getName())
                    .append("/index.html'>")
                    .append(sub.getName())
                    .append("</a></li>");
        }

        sb.append("</ul>");

        // Images
        sb.append("<h2>Images:</h2><div class='container'>");
        sb.append("<ul style='list-style-type: none;'>");

        for (ImageFile img : dir.getImages()) {
            sb.append("<li>&bull; <a href='")
                    .append(img.getName())
                    .append(".html'>")
                    .append(img.getName())
                    .append("</a></li>");
        }
            sb.append("</ul>");

        if (dir.getImages().isEmpty())
            sb.append("<p>Images not found in this directory</p>");

        sb.append("</div></body></html>");

        return sb.toString();
    }

    private String buildImagePage(IndexFile dir, int index) {

        ImageFile img = dir.getImages().get(index);

        Path homePath = Path.of(mainDirPath, "index.html");
        Path currentPath = Path.of(dir.getPath());
        Path relativeHome = currentPath.relativize(homePath);
        String homePage = relativeHome.toString().replace("\\", "/");

        String prev = index > 0
                ? dir.getImages().get(index - 1).getName() + ".html"
                : "";

        String next = index < dir.getImages().size() - 1
                ? dir.getImages().get(index + 1).getName() + ".html"
                : "";

        return """
        <html>
        <head>
            <meta charset='UTF-8'>
            <title>%s</title>
            <style>
                body { 
                    text-align: center; 
                }
                img { 
                    max-width: 90%%; 
                    max-height: 90vh; 
                    display: block;
                    margin: 25px auto 0 auto;
                }
                .nav {
                    font-size: 38px;
                    margin: 15px;
                    text-decoration: none;
                }
            </style>
        </head>
        <body>
            <div>
                <h1><a href="%s">Home Page</a></h1>
            </div>
            <hr>
            <div>
                <a class="nav" href="index.html">^^</a>
            </div>
            <hr>
            <div style="margin-top: 15px;">
                <a class="nav" href="%s"><<</a>
                <span class="nav" style="font-weight:bold;">%s</span>
                <a class="nav" href="%s">>></a>
            </div>
            <a href="%s">
                <img src="%s">
            </a>
        </body>
        </html>
        """.formatted(
                img.getName(),
                homePage,
                prev,
                img.getName(),
                next,
                next,
                img.getName()
        );

    }
}
