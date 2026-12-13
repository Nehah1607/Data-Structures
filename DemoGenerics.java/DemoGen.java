public class DemoGen 
{
   public static void main(String[] args)
   {
    Box<Integer> Box = new Box<Integer>(10);
    int value=Box.get();
    System.out.println(value);

    // Box.set("Neha");
    Box<String> myBox= new Box<String>("Neha");
    System.out.println(myBox.get());

    Pair<String,Integer> testPair = new Pair<String,Integer>("algo",10);
    System.out.println(testPair.getKey());
    
   }
     
}