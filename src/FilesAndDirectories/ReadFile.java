package FilesAndDirectories;


//import java.io.File;
//import java.io.FileReader;
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.List;
public class ReadFile {
    public static void main(String[] args) {
       // Path file = Paths.get("example2.txt");


//        try(BufferedReader br = new BufferedReader(new FileReader(file))){
//            String line;
//            while((line = br.readLine()) != null){
//                System.out.println(line);
//            }
//
//        }catch(IOException e){
//            System.out.println(e.getMessage());
//        }
        Path path = Paths.get("example.txt"); // make sure the file exists here

        try {
            List<String> lines = Files.readAllLines(path); // read all lines
            for (String line : lines) {
                System.out.println(line); // print each line
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
