class LSearch {
    
    int search(int arr[], int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            if (arr[i] == target)
                return i;
        }
        return -1;
    }
}

public class LinearSearch{
    public static void main(String[] args) {
        
        LSearch ls = new LSearch();
        int arr[] = {50,67,34,56,90,23,45};
        System.out.println(ls.search(arr, 90));
    }
}
