public class SinglyLinkedList
{
    private Node head;
    private int count;
    SinglyLinkedList()
    {
        this.head=null;
        this.count =0;
    }
    public void printAllNodes()
    {
        System.out.println();
        System.out.print("head->");
        //1-list is empty
        if(this.head==null)
        {
            System.out.println("null");
            return ;
        }
        else
        {
            Node walker=this.head;
            while(walker!=null)
            {
                System.out.print(walker.data+"->");
                walker=walker.next;
            }
            System.out.println("null");
        }
    }

    void insertAtStart(int value)
    {
        Node newNode= new Node(value);
        //1 when list is empty
        if(this.head == null)
        {
            this.head=newNode;
        }
        else //#2 & 3 - when list has one or more nodes
        {
            newNode.next=this.head;
            this.head=  newNode;
        }
        this.count++;
    }

    void insertAtEnd(int value)
    {
        Node newNode=new Node(value);

        //#1 when list is empty
        if(this.head==null)
        {
            this.head=newNode;
            return ;
        }
        else
        {
            Node currentNode= this.head;
            while(currentNode.next!=null)
            {
                currentNode=currentNode.next;
            }
            currentNode.next=newNode;
        }
    }
    void insertAtPosition(int value,int position)
    {
        if( position < 1 || position > this.count+1)
        {
            System.out.println("Invalid position");
            return ;
        }
        if(position==1)
        {
            this.insertAtStart(value);
            return ;
        }
        if(position==this.count+1)
        {
            this.insertAtEnd(value);
            return ;
        }
        Node currentNode=this.head;
        int count = 1;
        //step 1-create a new node
        Node newNode=new Node(value);

        //step 2-take the currentNode to position-1 node
        while(count < position-1)
        {
            currentNode=currentNode.next;
            count++;
        }
        //step 3
        newNode.next=currentNode.next;

        //step 4
        currentNode.next=newNode;

        //step 5
        this.count++;
    }
    boolean searchKey(int key)
    {
        if(this.head==null)
        {
            System.out.println("list is empty");
            return false;
        }
            Node walker = this.head;

            while(walker!=null)
            {
                if(walker.data==key)
                {
                System.out.println("key is found");
                return true;
                }
            walker=walker.next;
            }
            System.out.println("key is not found");
            return false;
        }

    void deleteAtStart()
    {
        //list is empty
        if(this.head == null)
            return ;

        //single node and multiple nodes
        this.head=this.head.next;
        this.count--;
    }

    void deleteAtEnd()
    {
        //list is empty
        if(this.head==null)
            return ;

        //list has only one node
        if(this.head.next==null)
        {
            this.head=null;
            return ;
        }
        //list as many nodes-Go to the last but one
        Node walker =this.head;
        while (walker.next.next != null) 
        {
            walker=walker.next;
        }
        walker.next=null;
        this.count--;
    }

    void deleteAtPosition(int position)
    {
        if(position < 1 || position > this.count)
        {
            System.out.println("Invalid position");
            return ;
        }
        if(position==this.count)
        {
            this.deleteAtEnd();
            return ;
        }
        Node walker =this.head;
        count=1;
        while(count<position-1)
        {
            walker=walker.next;
        }
        walker.next=walker.next.next;
        this.count--;
    }

    void createLoop()
    {
        Node lastNode =this.head;
        while (lastNode.next != null) 
        {
            lastNode=lastNode.next;
        }
        lastNode.next=this.head;
    }
    // boolean isLoopPresent()
    // {
    //     boolean isloopExist =false;
    //     //Empty 
    // }
   
    int getMiddleNodeValue()
    {
        if(this.head==null)
            return -1;

        if(this.head.next==null)
            return this.head.data;

        Node fast=this.head;
        Node slow=this.head;

        while ((fast!=null && fast.next!=null)) 
        {
            fast =fast.next.next;
            slow=slow.next;
        }
    }
}

