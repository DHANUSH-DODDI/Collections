package FilesAndDirectories;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class WriteFile {
    public static void main(String[] args) {
        Path path = Paths.get("example.txt");
        List<String> lines = Arrays.asList(
                "Hello World",
                "This is using NIO Files.write"
        );

        try {
            Files.write(path, lines);  // writes all lines at once
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
