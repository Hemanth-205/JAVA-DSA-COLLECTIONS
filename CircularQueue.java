class Circular{
    int [] arr = new int[5];
    int front = -1;
    int rear = -1;

    void enqueue(int data)
    {
        if(front == (rear+1)%arr.length)
        {
            throw new IndexOutOfBoundsException();
        }
        if(front == -1)
            front = 0;

        rear = (rear+1)%arr.length;
        arr[rear] = data;
    }

    int dequeue()
    {
        if(front == -1)
        {
            throw new IndexOutOfBoundsException();
        }
        int dummy = arr[front];
        if(front == rear)
        {
            front = -1;
            rear = -1;
        }
        else
            front = (front+1)%arr.length;
        return dummy;
    }
    int peek()
    {
        if(front == -1)
        {
            throw new IndexOutOfBoundsException();
        }
        return arr[front];
    }
}

public class CircularQueue{
    public static void main(String[] args) {
        Circular c = new Circular();
        c.enqueue(89);
        c.enqueue(55);
        c.enqueue(78);
        c.enqueue(66);
        c.enqueue(62);

        System.out.println(c.dequeue());
        System.out.println(c.peek());   
        c.enqueue(100);

System.out.println(c.front);
System.out.println(c.rear);
System.out.println(c.peek());   
    }
}