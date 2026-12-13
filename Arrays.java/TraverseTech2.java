public class TraverseTech2 
{
    void printReverseArray(int[]nums) //10,20,30,40
    {
      for(int i=nums.length-1;i>=0;i--)
      {
        System.out.print(nums[i]+" ");
      }
    }
    

    void printIndexAndValue(int[]nums)
    {
         System.out.println("\nIndex value code");
        for(int i=0;i<=nums.length;i++)//left to right -->single pointer
        {
           
            System.out.println("Index :"+" "+ i +" "+"Value:"+" "+nums[i]);
        }
    }
     
    //print first half
    void printFirstHalf(int[]nums)
    {
        //for(int i=0;i<nums.length/2;i++)
        for(int i=0;i<=(nums.length)/2;i++)
        {
            System.out.print(nums[i]+" ");
        }
    }
    //homework print second half

    void printSecondHalf(int[]nums)
    {
       
        for(int i= nums.length/2;i<nums.length;i++)
        {
            System.out.print(nums[i]+" ");
        }
    }

    //alternate
    void printAlternateFromStart(int[]nums)
    {
        System.out.println("\n\nPrint alt from start");
        for(int i=0;i<nums.length;i+=2)
        {
            System.out.println(nums[i]+" ");
        }
    }

    //Alt from end
    void printAlternateFromEnd(int[]nums)
    {
        System.out.println("\n\nPrint alt from end");
        for(int i=nums.length-1;i>=0;i-=2)
        {
            System.out.println(nums[i]+" ");
        }
    }
     
    void printEvenIndexValues(int[]nums)
    {
        System.out.println("\n\nprint even index values");
        {
            for(int i=0;i<nums.length;i++)
            {
              if (i%2==0)
              {
                System.out.println(nums[i]+" ");
              }
            }
        }
    }

    void printOddIndexValues(int[]nums)
    {
        System.out.println("\n\nprint odd index values");
        {
            for(int i=0;i<nums.length;i++)
            {
              if (i%2!=0)
              {
                System.out.println(nums[i]+" ");
              }
            }
        }
    }

    void printGreaterThanGiven(int[]nums,int number)
    {
        System.out.println("\n\nPrint greater then given");
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]>number)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }

    //less than 40--home work

    void printLesserThanGiven(int[]nums,int number)
    {
        System.out.println("\n\nPrint lesser then given");
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]<number)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }



    //between given elements
    void printBetweenGivenElement(int[]nums,int num1,int num2)
    {
        System.out.println("\n\nPrint between elements");
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]>num1 && nums[i]<num2)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }

    //divisible by number
    void divByNumber(int[]nums,int number)
    {
        System.out.println("\n\nPrint divisible by number");
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]%number==0)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }

    //multiples of 20 idre matra print maadu
    //even idre matra
    //odd idre  matra

    public static void main(String[] args) 
    {
        TraverseTech2 obj = new TraverseTech2();
        int []nums = {10,20,30,40};
        obj.printReverseArray(nums);
        obj.printIndexAndValue(nums);
        obj.printFirstHalf(nums);
        obj.printSecondHalf(nums);
        obj.printAlternateFromStart(nums);
        obj.printAlternateFromEnd(nums);
        obj.printEvenIndexValues(nums);
        obj.printOddIndexValues(nums);
        obj.printGreaterThanGiven(nums,10);
        obj.printLesserThanGiven(nums,40);
        obj.printBetweenGivenElement(nums,10,20);
        obj.divByNumber(nums, 20);

    }
}
