public class MainMyQueue 
{
public static void main(String[] args)
{
    MyQueue q = new MyQueue(5);

    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.enqueue(40);

    q.display();

    System.out.println("First: " + q.first());
    System.out.println("Last: " + q.last());

    System.out.println("Deleted: " + q.dequeue());

    q.display();

    System.out.println("Is Empty: " + q.isEmpty());
    System.out.println("Is Full: " + q.isFull());
}
}
