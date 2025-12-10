import java.util.ArrayDeque;

public class CollQArrdeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> num=new ArrayDeque<>();
        num.push(19);
        num.push(19);
        num.push(98);
        System.out.println(num);
        num.pop();   //pop is remove the last element
        System.out.println(num);

    }
}
