public class DSA 
{
    public static void main(String[] args) 
    {
        SinglyLinkedList singlyList = new SinglyLinkedList();
        SinglyLinkedList luckyNumbers = new SinglyLinkedList();
       
        singlyList.printAllNodes();
        singlyList.insertAtStart(100);
        singlyList.printAllNodes();

        singlyList.insertAtStart(101);
        singlyList.printAllNodes();

        luckyNumbers.insertAtStart(10);
        luckyNumbers.printAllNodes();

        singlyList.insertAtStart(102);
        singlyList.printAllNodes();

        luckyNumbers.insertAtStart(20);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtEnd(1);
        luckyNumbers.printAllNodes();

        singlyList.insertAtEnd(500);
        singlyList.printAllNodes(); 
        
        luckyNumbers.printAllNodes();
        luckyNumbers.insertAtPosition(80, 2);
        luckyNumbers.printAllNodes();
        luckyNumbers.searchKey(10);

        luckyNumbers.deleteAtEnd();
        luckyNumbers.printAllNodes();

        luckyNumbers.deleteAtPosition(2);
        luckyNumbers.printAllNodes();
    }
}
