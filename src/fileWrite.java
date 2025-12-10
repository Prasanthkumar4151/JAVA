import java.io.File;
import java.io.FileWriter;

public class fileWrite {
    public static void main(String[] args) {
        File obj = new File("six.txt");
        try {
            if (obj.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("failed to create");
            }
            FileWriter obj1 = new FileWriter("six.txt");
            obj1.write("Bangalore coldest city");
            obj1.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

