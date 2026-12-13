public class stackHomeMain 
{
    public static void main(String[] args)
    {
      StackHome stack = new StackHome();
      stack.push(10);
      stack.push(20);
      stack.push(30); 
      System.out.println();
      stack.display();
      System.out.println();
      int res=stack.countElements();
      System.out.println("No of elements in stack "+res);


    }
}
