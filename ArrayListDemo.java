import java.util.*;
public class ArrayListDemo {
    public static void main(String[] args) {
    
    ArrayList <Integer> list = new ArrayList<>();

    list.add(90);
    list.add(89);
    list.add(45);

    list.get(0);

    System.out.println(list);
    list.set(2,89);
    System.out.println(list);

    list.remove(1);
    System.out.println(list);

    System.out.println(list.contains(45));

    System.out.println(list.isEmpty());
    }
}
