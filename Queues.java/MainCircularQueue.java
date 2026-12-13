public class MainCircularQueue 
{
    public static void main(String[] args) 
    {
        CircularQueue  q = new CircularQueue(7);

        System.out.println("Initially");
        q.display();
        System.out.println("\n enqueue ops");
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.out.println("\nCurrent queue elements");
        q.display();

        System.out.println("\nFront element :"+q.front());

        System.out.println("\nTrying to insert 70");

        q.enqueue(70);

        System.out.println("Delete: "+q.dequeue());
        System.out.println("Delete: "+q.dequeue());
        //current queue -30 40 50 60
        System.out.println("\nQueue elements after deletion of 10 and 20");
        q.display();

        System.out.println("Front element Now:"+q.front());
        System.out.println("\nTrying to insert 70 and 80");

        q.enqueue(70);
        q.enqueue(80);

        System.out.println("Now the queue elements are:");
        q.display();

        System.out.println("front element:"+q.front());


    }
}
