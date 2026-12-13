public class ArrayOps
{
    //Blue print
    int []array;
    int length;
    int rightIndex; //this is size of the array = number of elements in array
    
    public  ArrayOps()
    {
        //Decoration
        length = 5;
        array=new int[length];
        rightIndex=0;
        }
        //insert at end
        public  void insertAtEnd(int value)
        {
        //Array is full
        if (rightIndex==length)
        {
            System.out.println("Array is full");
            return;
        }
        else    
        {
            array[rightIndex]=value;
            rightIndex++;
        }
    }

    public  void insertAtStart(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return ;
        }
        else
        {
            //Shift elements
            for(int i = rightIndex-1;i>=0;i--)
            {
                array[i+1]=array[i];
            }
            //insert
            array[0]=value;
            rightIndex++; //increase size as u hv inserted one extra element
        }
    }
    
    //insert at any position
    public void insertAtAnyPosition(int position,int value)
    {
       if(rightIndex==length)
       {
        System.out.println("Array is full");
       }

       //edge case - 2
       if(position < 0 || position>rightIndex )
       {
        System.out.println("Invalid position");
        return;
       }

       //shift and insert
       for(int i=rightIndex-1;i>=position;i--)
       {
        array[i+1]=array[i];
       }
       array[position]=value;
       rightIndex++; 
    }

    //==============Deletion=============================
    //Delete at end

    public  void deleteFromEnd()
    {
        if (rightIndex==0)
        {
            System.out.println("Empty");
            return ;
        }
        rightIndex--;
        array[rightIndex]=0;
    }
    
    //Delete at start
    public   void deleteFromStart()
    {
        if (rightIndex==0)
        {
            System.out.println("Empty");
            return ;
        }
        for(int i=0;i<rightIndex-1;i++)
        {
            array[i]=array[i+1];
        }
        rightIndex--;
        array[rightIndex]=0;
    }

    //Delete at any position
    public   void deleteFromAnyPosition(int position)
    {
        if (rightIndex==0)
        {
            System.out.println("Array is empty");
            return;
        }
        if(position<0 ||position>rightIndex)
        {
            System.out.println("Invalid position");
            return ;
        }
        for(int i=position;i<rightIndex;i++)
        {
            array[i]=array[i+1];
        }
        rightIndex--;
        array[rightIndex]=0;
    }
    
    public  void printElements()
    {
        System.out.println("Index\tValue");
        for(int i=0;i<length;i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("Size: "+rightIndex);
        System.out.println();
    }
}
