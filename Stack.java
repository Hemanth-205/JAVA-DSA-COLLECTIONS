class StackDemo {

    int [] arr = new int[2];
    int top = -1;

    void push(int data)
    {
        if(top == arr.length-1)
        {
            System.out.println("Stack Overflow");
            return ;
        }
        top ++;
        arr[top] = data;
    }

    int pop()
    {
        if(top == -1)
        {
            throw new IllegalStateException("The Stack UnderFlow");
        }
        int dummy = arr[top];
        top -- ;
        return dummy;
        
    }

    int peek()
    {
        if(top == -1)
        {
            throw new IllegalStateException("The Stack UnderFlow");
        }

        return arr[top];
    }
}

public class Stack
{
    public static void main(String[]args)
    {
        StackDemo sd = new StackDemo();

        sd.push(89);
        sd.push(87);
        sd.push(56);

       System.out.println( sd.pop());
       System.out.println(sd.peek()); 
    }
}
