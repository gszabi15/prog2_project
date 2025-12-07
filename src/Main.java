
import java.io.File;
import java.util.Arrays;

import service.DirectoryScannerService;
import service.FileCleanerService;
import service.HtmlGeneratorService;
import model.IndexFile;

void main(String[] args) {
    if (args.length == 0 || args.length > 4) {
        System.out.println("Usage: prog2_project <directory> <switches>");
        System.out.println("Switches:\n\t--clear : delete all HTML files on directory.");
        return;
    }

    String root = args[0];
    File rootDirFile = new File(root);

    if (!rootDirFile.exists() || !rootDirFile.isDirectory()) {
        System.out.println("Directory not existing: " + root);
        return;
    }

    //clear
    FileCleanerService cleaner = new FileCleanerService();

    if (Arrays.asList(args).contains("--clear")) {
        cleaner.deleteHtmlFiles(rootDirFile.getPath());
        return;
    }
    cleaner.deleteHtmlFiles(rootDirFile.getPath());


    HtmlGeneratorService generator = new HtmlGeneratorService();
    DirectoryScannerService scanner = new DirectoryScannerService();

    System.out.println("Root Directory: " + root);

    IndexFile rootDir = scanner.scanDirectory(rootDirFile.getPath(), null);
    generator.generateHtml(rootDir);

    System.out.println("Main Page: " + root + "index.html");
}