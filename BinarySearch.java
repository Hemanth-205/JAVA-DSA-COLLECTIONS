import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {3,7,2,8,9,5};
        int target = 88;
        Arrays.sort(arr);
        int result = -1;
        int left = 0;
        int right = arr.length-1;

        while(left<=right)
        {
            int mid = left+(right-left)/2;

            if(arr[mid] == target)
            {
                result = mid;
                break;
            }
            else if(arr[mid]<target)
            {
                left = mid+1;
            }
            else{
                right = mid -1;
            }

        }
        System.out.println(result);
    }
}
