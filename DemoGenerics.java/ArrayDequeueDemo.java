import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeueDemo 
{
    void main()
    {
        demoArrayDequeue();
    }

    public static void demoArrayDequeue()
    {
        ArrayDeque<Integer>mydata = new ArrayDeque<>();
        Queue<Integer>myQueue = new ArrayDeque<>();

        //stack
        mydata.push(1);
        mydata.push(2);
        System.out.println(mydata);
        System.out.println(mydata.pop());

        //Queue
        mydata.offer(1);
        mydata.offer(1);
        System.out.println(mydata.poll());

        //Doubly ended queue
        mydata.addFirst(1);
        mydata.addFirst(2);
        System.out.println(mydata);
        System.out.println(mydata.removeFirst());
        mydata.addLast(2);
        mydata.addLast(3);
        System.out.println(mydata);
        System.out.println(mydata.removeLast());
    }
}
