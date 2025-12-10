import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

public class FileReader0 {
    public static void main(String[] args) {
        try (FileInputStream obj = new FileInputStream("Seven.txt"))
        {
            int c;
            while((c=obj.read())!=-1){
                System.out.print((char)c);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
//public class FileReader0 {
//    public static void main(String[] args) {
//        try (FileReader obj = new FileReader("Seven.txt"))
//        {
//            int c;
//            while((c=obj.read())!=-1){
//                System.out.print((char)c);
//            }
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
//}
