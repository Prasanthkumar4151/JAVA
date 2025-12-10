import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class CollSet {
    public static void main(String[] args) {
//         tree set
        TreeSet<Integer> n=new TreeSet<>();//change hash-> tree
        n.add(3);
        n.add(4);
        n.add(0);
        n.add(6);
        n.add(8);
        n.add(12);
        n.remove(0);
        System.out.println(n);
        System.out.println(n.contains(0));
        n.iterator();
        System.out.println(n);
        System.out.println(n.isEmpty());
        System.out.println(n.ceiling(5));// ceiling->only next highest num(==)
        System.out.println(n.floor(5)); //floor->only next lowest num(==)
        System.out.println(n.higher(2));
        System.out.println(n.lower(2));


//


//         Hashtree
//        Set<Integer> n=new HashSet<>();
//        n.add(3);
//        n.add(4);
//        n.add(0);
//        n.add(6);
//        n.remove(0);
//        System.out.println(n);
//        System.out.println(n.contains(0));
//        n.iterator();
//        System.out.println(n);
//        n.clear();
//        System.out.println(n);
//        System.out.println(n.isEmpty());


    }
}
