import java.io.File;

public class FileCreate {
    public static void main(String[] args) {
        File obj=new File("Krish.txt");
        try{
            if(obj.createNewFile()) {
                System.out.println("File created successfully");
            }
            else{
                System.out.println("File not created ");
            }
        } catch (Exception e) {
            System.out.println();

        }
    }
}
