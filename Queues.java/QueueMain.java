public class QueueMain 
{
    public static void main(String[] args) 
    {
        QueueArray obj =new QueueArray(5);
        obj.display();
        obj.enqueue(20);
        obj.enqueue(30);
        obj.enqueue(40);
        obj.enqueue(50);
        obj.display();
        obj.enqueue(60);
        
        obj.display();
        obj.dequeue();
        obj.display();
        obj.isEmpty();
        obj.isFull();
        

    }
}
