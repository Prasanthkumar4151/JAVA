import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FilereadAlll {
    public static void main(String[] args) {
        try {
            List<String> a= Files.readAllLines(Paths.get("Seven.txt"));
            for(String s:a){
                System.out.println(s);
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
