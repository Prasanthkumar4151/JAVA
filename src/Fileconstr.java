import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Fileconstr {
    public static void main(String[] args) {
        String content ="Hello java full stack";
        try(FileOutputStream obj=new FileOutputStream("Seven.txt"))
        {
            byte[] bytes=content.getBytes();
            obj.write(bytes);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}

//import java.io.FileOutputStream;
//
//public class Fileconstr {
//    public static void main(String[] args) {
//        String s="three.txt";
//       try (FileOutputStream obj=new FileOutputStream(s))
//        {
//            System.out.println("File created Successfully");
//        }
//        catch(Exception e){
//            System.out.println("Failed to create");
//        }
//    }
//}
