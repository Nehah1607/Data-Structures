public class QueueArray 
{
    int size;
    int front;
    int rear;
    int []queue;

    QueueArray(int size)
    {
        this.size=size;

        queue = new int[size];
        front =-1;
        rear=-1;
    }

    //enqueue
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }
        rear++;
        queue[rear]=value;
        System.out.println(value + "inserted");
    }

    //dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        front++;
        return queue[front];
    }

    //isEmpty
    public boolean isEmpty()
    {
        return  front == rear;
    }

    //isFull
    public boolean isFull()
    {
        return rear==size-1;
    }
    
    //first element
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return  queue[front+1];
    }

    //last element
    public int last()
    {
        if (isEmpty())
        {
            System.out.println("Queue empty");
            return -1;
        }
        return queue[rear];
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Nothing to display");
            return ;
        }
        System.out.println("Front");
        for(int i=front+1;i<=rear;i++)
        {
            System.out.println(queue[i]);
            System.out.println("---------");
        }
        System.out.println();
    }
}
