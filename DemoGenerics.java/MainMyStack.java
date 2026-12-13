public class MainMyStack 
{
    public static void main(String[] args)
    {
        MyStack  stack = new MyStack(5);

        System.out.println("Initially");

        System.out.println("Is Empty: " + stack.isEmpty());

        System.out.println("Pushing Elements");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Is Empty: " + stack.isEmpty());

        System.out.println("Peek Operation");

        System.out.println("Top Element: " + stack.peek());

        System.out.println("Pop Operation");

        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());

        System.out.println("After Pop");

        System.out.println("Top Element: " + stack.peek());

        System.out.println("Testing Full Stack");

        stack.push(60);
        
        System.out.println("Final Operations");

        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());

        System.out.println("Is Empty: " + stack.isEmpty());

        System.out.println("Pop on Empty Stack:");
        System.out.println(stack.pop());
    }
}

