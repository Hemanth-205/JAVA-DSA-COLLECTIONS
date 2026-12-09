import java.util.Stack;
public class CustomStack {
    public static void main(String[] args) {
        Stack <Integer> sk = new Stack <>();
        // java.util.Stack<Integer> sk = new java.util.Stack<>();

        sk.push(10);
        sk.push(20);
        sk.push(30);

        System.out.println(sk);
        System.out.println(sk.pop());
        System.out.println(sk.peek());
    }
    
}
