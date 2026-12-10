import java.util.HashMap;

public class CustomHashMap {
    public static void main(String[] args) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int[] arr = {1,1,2,3,2,3,4,4,5,5,6,7,7,7,8,8,8,8,9,0};

        // hm.put(101, "Hemanth");
        // hm.put(102, "Harshini");
        // hm.put(103, "Gopalakrishnan");
        // hm.put(104,"Revathy");

        // System.out.println(hm.get(101));
        // System.out.println(hm.remove(104));
        // System.out.println(hm.containsKey(104));
        // System.out.println(hm.containsValue("Hemanth"));
        // System.out.println(hm.size());
        // System.out.println(hm.isEmpty());

        // FREQUENCY COUNT

        for(int i=0;i<arr.length;i++)
        {
            if(hm.containsKey(arr[i]))
            {
                hm.put(arr[i], hm.get(arr[i])+1);
            }
            else
            {
                hm.put(arr[i], 1);
            }
        }

        System.out.print(hm);
        

    }
}
