public class ArrayPractice1 
{
    public void reverseArray(int[]a)
    {
        for(int i=a.length-1;i>=0;i--)
        {
         System.out.println(a[i]);
        }
    }
    public void LargestInArray(int[]a)
    {   int max=0;
        for(int i=0;i<a.length;i++)
        {
          if(max<a[i])
          {
            max=a[i];
          }
        }
        System.out.println("Largest:"+max);
    }

    public void CountEvenOdd(int[]a)
    {
     int even=0;
     int odd=0;
     for(int i = 0;i< a.length;i++)
     {
        if (a[i]%2==0)
        {
            even+=1;
        }
        else
        {
        odd+=1;
        }
     }
     System.out.println("oddcount:"+odd);
     System.out.println("even:"+even);
    }

    public void PositiveNegZero(int[]a)
    {   
        int positive=0;
        int neg=0;
        int Zero=0;
        for(int i=0;i<a.length;i++)
        {
            if (a[i]>0)
            {
                positive+=1;
            }
            else if(a[i]<0)
            {
                neg+=1;
            }
            else if (a[i]==0)
            {
                Zero+=1;
            }
        }
        System.out.println(positive);
        System.out.println(neg);
        System.out.println(Zero);
    }
    
    int SearchNumber(int[]a)
    {
      int NumberToSearch=4;
      for(int i=0;i<a.length;i++)
      {
        if (NumberToSearch==a[i])
        {
            return a[i];
        }
      }
      return -1;
    }


    
    void evenIndex(int[]a)
    { 
        System.out.println();
        for(int i=0;i<a.length;i++)
        {
          if(i%2==0)
          {
            System.out.println(a[i]);
          }
        }
    }

    public static void main(String[] args) 
    {
        int[]a={2,100,5,4,-1,56,200,3};
        ArrayPractice1 obj = new ArrayPractice1();
        obj.reverseArray(a);
        obj.LargestInArray(a);
        obj.CountEvenOdd(a);
        obj.PositiveNegZero(a);
        int result = obj.SearchNumber(a);
        System.out.println(result);
        obj.evenIndex(a);
    }
}
