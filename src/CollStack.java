import java.util.Stack;

public class CollStack {
    public static void main(String[] args) {
        Stack<Integer> num=new Stack<>();
        num.push(19);
        num.push(19);
        num.push(98);
        System.out.println(num);
        num.pop();   //pop is remove the last element
        System.out.println(num);
        System.out.println(num.isEmpty());
        System.out.println(num.capacity());
//        System.out.println(num.iterator());
    }
}
