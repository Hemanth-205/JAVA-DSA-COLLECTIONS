import java.util.*;
public class Twopointer {
    public static void main(String[] args) {
        int arr[] = {7,8,3,4,1,2};
        Arrays.sort(arr);
        int target = 8;
        int left = 0;
        int right = arr.length - 1;

        while(left < right)
        {
            int sum = arr[left]+arr[right];

            if(sum == target)
            {
                System.out.println(arr[left]+ " "+ arr[right]);
                return ;
            }
            else if(sum<target)
            {
                left++;
            }
            else if(sum > target)
            {
                right--;
            }
            
        }
        System.out.println("Not Found");
    }
}
        
 
