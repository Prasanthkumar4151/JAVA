import java.io.File;

public class Filedelete1 {
    public static void main(String[] args) {
        File obj=new File("Seven.txt");
        if(obj.exists())
        {
            if(obj.delete()){
                System.out.println("File delete successfully");
            }
            else {
                System.out.println("Failed to delete");
            }
        }
        else{
            System.out.println("File not created");
        }
    }
}
