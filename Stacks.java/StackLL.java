public class StackLL
{
    Node top;
    StackLL()
    {
        top=null;
    }
    //push
    public void push(int value)
    {
        Node newNode = new Node(value);
        newNode.next=top;
        top=newNode;
        
        System.out.println(value +" pushed");
    }

    //pop
    public int pop()
    {
        if (isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int value=top.data;

        top=top.next;

        return value;
    }

    //peek -- top element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    //peek at position
    //posn starts from 1 (top= posn - iii4ii4944u91)
    public int peek(int position)
    {
        if(position <=0)
        {
            System.out.println("Invalid position ");
            return -1;
        }
        Node temp=top;
        int count=1;
        while(temp!=null && count< position)
        {
            temp=temp.next;
            count++;
        }
        if(temp==null)
        {
            System.out.println("Position does not exist");
            return-1;
        }
        return temp.data;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top==null;
    }
    
    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;
        }
        System.out.println("Top");

        Node temp =top;
        while(temp!=null)
        {
            System.out.println("| "+temp.data+" | ");
            System.out.println("------------");
            temp=temp.next;
        }
    }
}