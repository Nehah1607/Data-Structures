//circular using array
//Approach:
//1.One array location is left empty --sacrifice
//bcoz:to handle empty and full case
//2.front points to the empty location befr the first element
//3.rear points to last inserted element
//empty cond :front==rear
//full cond:(rear+1)%size
//Because one location is always empty,an array of size N can store only N-1 elements
//time compl
//enqueue-o(1)
//dequeue-o(1)
//space:o(n)
public class CircularQueue 
{
    int size;
    int rear;
    int front;
    int []queue;
    //constructor-creates a circular queue
    //initially front and rear are 0
    //queue is empty now
    public CircularQueue(int size)
    {
        this.size=size;
        front =0;
        rear=0;
        queue = new int[size];
    }

    //check for if queue is full
    //queue becomes full when the next posn of raer becomes equal to front
    public boolean isFull()
    {
        return (rear+1)%size==front;
    }
    //check empty
    //queue becomes empty when front points to posn of rear
    public boolean isEmpty()
    {
        return front==rear;
    }

    //enqueue -insert an element
    //steps:
    //1.check if the queue is full
    //2.move rear and step ahead
    //3.queue[rear]=value
    public void enqueue(int value)
    {
       if(isFull())
       {
         System.out.println("Queue is full");
         return;
       }
       rear=(rear+1)%size;
       queue[rear]=value;
    } 

    //dequeue -- deletes element
    //steps :
    //1.check for empty
    //2.move front
    //3.return deleted element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        front =(front+1)%size;
        return  queue[front];
    }

    //see whats at front -- front()/peek()
    //returns the front element without removing it.
    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[(front+1)%size];
    }

    //display
    public void display()
    {
       if(isEmpty())
       {
        System.out.println("queue is empty");
        return;
       }

       int i=(front+1)%size;

       do
       {
        System.out.println(queue[i]+" ");
        i=(i+1)%size;
       }
       while(i!=(rear+1)%size);
       System.out.println();

    }




}
