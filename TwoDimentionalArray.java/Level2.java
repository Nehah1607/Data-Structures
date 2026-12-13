public class Level2 
{
    public static int ReturnSumOfMatrix(int[][]arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                sum+=arr[i][j];
            }
        }
        return sum;
    }

    //print max
    public static int getMax(int[][]arr)
    {
        int max=arr[0][0];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                 if(arr[i][j]>max)
                 {
                    max=arr[i][j];
                 }
            }   
        }
        return  max;
    }

    //get min
     public static int getMin(int[][]arr)
    {
        int min=arr[0][0];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                 if(arr[i][j]<min)
                 {
                    min=arr[i][j];
                 }
            }   
        }
        return  min;
    }

    //how many odd and even count
    public static  int[] getOddEvenCount(int[][]arr)
    {
        int oddCount=0;
        int evenCount=0;
      for(int i=0;i<arr.length;i++)
      {
        for(int j=0;j<arr[i].length;j++)
        {
            if(arr[i][j]%2==0)
            {
                evenCount+=1;
            }
            else
            {
                oddCount+=1;
            }
        }
      }
      return new int[]{evenCount,oddCount};
    }

    //search element in a matrix
   /*  public static boolean iskeyPresent(int[][]arr,int key)
    {
       
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j]==key)
                {
                   System.out.println("Element found at row "+i+"Element found at column "+j);
                   return  true;
                }
            }
        }
        System.out.println("Element  not found ");
        return false;
    }*/

    //sum of main diagonal
    public static void sumOfMainDiagonal(int[][]arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i][i];
        }
        System.out.println("sum of main diagonal: "+sum);
    }

    //sum of secondary diagonal
    public static void sumOfSecondaryDiagonal(int[][]arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++ )
        {
            sum+=arr[i][arr.length-1-i];
        }
        System.out.println("sum of secondary diagonal: "+sum);
    }

    //sum of rows
    public  static void SumOfRows(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int sum=0;
            for(int j=0;j<arr[i].length;j++)
            {
                sum+=arr[i][j];
                
            }
            System.out.println("Row "+i+" sum: "+sum);
        }
    }

    //sum of colums
    public static void SumOfCol(int[][]arr)
    { 
        for(int j=0;j<arr[0].length;j++)
        {
           int sum=0;
           for(int i=0;i<arr.length;i++)
           {
            sum+=arr[i][j];
           }
            System.out.println("column "+ j +" sum: "+sum);
        }
    }
    public static void main(String[] args) 
    {
       int [][]arr= {{3,5,9},{7,6,2},{4,8,1}};
       int result = ReturnSumOfMatrix(arr);
       System.out.println(result);
       System.out.println();
       int finalRes=getMax(arr);
       System.out.println("max value: "+finalRes);

       System.out.println();
       int res =getMin(arr);
       System.out.println("min value: "+res);

       System.out.println();
       int[]res1=getOddEvenCount(arr);
       System.out.println("Even count:"+res1[0]);
       System.out.println("odd count:"+res1[1]);

      //boolean found = iskeyPresent(arr,key)

      System.out.println();
      sumOfMainDiagonal(arr);
      sumOfSecondaryDiagonal(arr);

      System.out.println();
      SumOfRows(arr);

      System.out.println();
      SumOfCol(arr);
    }
}
