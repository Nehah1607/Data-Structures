public class stackMain 
{
    public static void main(String[] args) 
    {
        stackTwo1 stack = new stackTwo1();

        System.out.println("Is Empty: " + stack.isEmpty());
        System.out.println();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println();

        stack.display();
        System.out.println();

        System.out.println("Top Element : " + stack.stackTop());

        System.out.println();

        System.out.println("Elements at position 1: " + stack.peek(1));
        System.out.println("Elements at position 2: " + stack.peek(2));
        System.out.println("Elements at position 3: " + stack.peek(3));
        System.out.println("Elements at position 4: " + stack.peek(4));
        System.out.println("Elements at position 5: " + stack.peek(5));

        System.out.println();

        System.out.println("Deleted : " + stack.pop());
        System.out.println("Deleted : " + stack.pop());

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("Stack Is Empty : " + stack.isEmpty());
        System.out.println("Stack Is Full : " + stack.isFull());  
    }
    
}
