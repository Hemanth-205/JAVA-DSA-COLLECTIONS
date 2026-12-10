import java.util.Queue;
import java.util.LinkedList;
// import java.util.*;
public class CustomQueueCollection {
    public static void main(String[] args) {
        Queue <Integer> q = new LinkedList<>();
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
