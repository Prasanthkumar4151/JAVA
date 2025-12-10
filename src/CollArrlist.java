import java.util.ArrayList;
import java.util.List;

public class CollArrlist {
    public static void main(String[] args) {
        List<String> fruits=new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Grapes");
        System.out.println(fruits);
        System.out.println(fruits.size());

        fruits.add(1,"Juckfruit"); //add index to jk
        System.out.println(fruits);
        System.out.println(fruits.get(1));
        fruits.set(1,"Kivi");
        System.out.println(fruits);

        System.out.println(fruits.contains("hccyycuv"));//contain- checking keyword
        System.out.println(fruits.isEmpty());

        fruits.remove("Apple");
        fruits.addFirst("Grapes");
        fruits.addLast("Mango");
        System.out.println(fruits);



    }
}
