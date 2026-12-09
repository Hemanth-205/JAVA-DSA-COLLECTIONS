class CustomQueue {

    int arr[] = new int[5];
    int front = -1;
    int rear = -1;

    void enqueue(int data)
    {
        if(rear == arr.length-1)
        {
            throw new IndexOutOfBoundsException();
        }

        if(front == -1)
        {
            front = 0;
        }
        rear++;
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
        else{
            front++;
        }
        return  dummy;
    }

    int peek(){
         if(front == -1)
        {
            throw new IndexOutOfBoundsException("Queue Underflow");
        }
        int dummy = arr[front];
        return dummy;
    }

    void display()
    {
        if (front == -1)
        { 
        System.out.println("Queue is empty");
        return;}
        for(int i=front;i <= rear;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}

public class Queue{
    public static void main(String[] args) {
        CustomQueue cq = new CustomQueue();

        cq.enqueue(99);
        cq.enqueue(33);
        cq.enqueue(23);
        cq.enqueue(28);
        cq.enqueue(55);

        System.out.println(cq.dequeue());
        System.out.println(cq.peek());
        System.out.println("The final Stack");
        cq.display();

    }
}
