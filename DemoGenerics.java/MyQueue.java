
import java.util.ArrayList;

public class MyQueue
{
    ArrayList<Integer> values;
    int size;

    MyQueue(int size)
    {
        this.size = size;
        values = new ArrayList<>();
    }

    // enqueue
    public void enqueue(int data)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        values.add(data);
        System.out.println(data + " inserted");
    }

    // dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return values.removeFirst();
    }

    // first element
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return values.getFirst();
    }

    // last element
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return values.getLast();
    }

    // isEmpty
    public boolean isEmpty()
    {
        return values.isEmpty();
    }

    // isFull
    public boolean isFull()
    {
        return values.size() == this.size;
    }

    // display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Front");

        for(int i = 0; i < values.size(); i++)
        {
            System.out.println(values.get(i));
            System.out.println("--------");
        }

        System.out.println("Rear");
    }
}
