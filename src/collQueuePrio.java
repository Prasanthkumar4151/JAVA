import java.util.PriorityQueue;

public class collQueuePrio {
    public static void main(String[] args) {
        PriorityQueue<Integer> name=new PriorityQueue<>();
        name.offer(9);
        name.offer(4);
        name.offer(3);
        System.out.println(name);
        System.out.println(name.poll()); //remove ascendenting order
        System.out.println(name.peek()); //it display first number
    }
}