public class Array1 
{
   public static void main(String[] args) 
    {   
        //memory created
        ArrayOps myArray = new ArrayOps();
        System.out.println("Initialize Array");
        myArray.printElements();
        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);
        System.out.println("After inserting 10 and 20 at end");
        myArray.printElements();

        myArray.insertAtStart(5);
        myArray.printElements();

        System.out.println("\nAfter inserting 5 at start");

        myArray.insertAtAnyPosition(2,15);
        myArray.printElements();

        //invalid position
        myArray.insertAtAnyPosition(-1,99);
        myArray.insertAtAnyPosition(7,100);

        System.out.println("Insert after invalid positions");
        myArray.printElements();

        //Array full
        myArray.insertAtEnd(30);
        myArray.insertAtStart(1);
        myArray.printElements();
        // // myArray.insertAtAnyPosition(2, 30);
        myArray.printElements();


        //==========Deletion================================
        // int[] ={10,20,30,40,50}
        myArray.deleteFromEnd();
        System.out.println("After");
        myArray.printElements();

        myArray.deleteFromStart();
        System.out.println("After deletion");
        myArray.printElements();

        myArray.deleteFromAnyPosition(2);
        System.out.println("after deletion from position");
        myArray.printElements();


        
    }
}
  

