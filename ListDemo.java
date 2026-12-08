class ListDemoMain {
    int arr[] = new int[2];
    int size =0;

    void add(int data)
    {
        if(arr.length == size)
        {
            int newarr[] = new int[arr.length*2];
            for(int i=0; i<arr.length; i++)
            {
                newarr[i] = arr[i];
            }

            arr = newarr;
        }
        arr[size]=data;
        size++;
    }

    int get(int index)
    {
        if(index<0 || index>=size)
        {
            throw new IndexOutOfBoundsException();
        }

        return arr[index];

    }

    void set(int index, int data)
    {
        if(index<0 || index>=size)
        {
            throw new IndexOutOfBoundsException();
        }
        
        arr[index] = data;
    }

    void display()
    {
        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

}

public class ListDemo{
    public static void main(String[] args) {
    ListDemoMain lm = new ListDemoMain();

    lm.add(90);
    lm.add(190);
    lm.add(390);
    lm.add(987);
    lm.add(9450);

    System.out.println(lm.get(3));

    lm.set(3,55);

    lm.display();
    }
}
