public class StackHome 
{
    int size;
    int top;
    int []stack;

    StackHome()
    {
        this.size=5;
        top=-1;
        stack =new int[size];
    }

    void push(int value)
    {
         if(top==size-1)
         {
            System.out.println("stack is full");
         }
         else
         {
            top++;
            stack[top]=value;
            System.out.println(value+" inserted into stack");
         }
    }

    void display()
    {
        if(top==-1)
        {
            System.out.println("Stack is empty");
        }
        else
        {
            for(int i=top;i>=0;i--)
            {
                System.out.println(stack[i]);
            }
        }
    }

    int countElements()
    {
        int count=0;
        for(int i=top;i>=0;i--)
        {
            count++;
        }
        return count;
    }

}
