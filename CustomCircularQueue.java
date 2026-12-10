import java.util.ArrayDeque;
// import java.util.LinkedList;
import java.util.Queue;
public class CustomCircularQueue {
    public static void main(String[] args) {
        Queue <Integer> q = new ArrayDeque<>();
        q.offer(89);
        q.offer(45);
        q.offer(89);
        q.offer(67);

        System.out.println(q.poll());
        System.out.println(q.peek());
        
        q.offer(55);

        System.out.println(q);
    }
    
}
