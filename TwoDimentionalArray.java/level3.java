public class level3 
{  
    public static  void ReverseMatrix(int[][]arr)
    {
        
        for(int i=0;i<arr.length;i++)
        {  
            int leftIndex=0;
            int rightIndex=arr[0].length-1;  
        while( leftIndex < rightIndex)
        {
            int temp =arr [i] [leftIndex];
            arr[i][leftIndex]=arr [i] [rightIndex];
            arr[i][rightIndex]=temp;
            leftIndex++;
            rightIndex--;
        }
        }
    }

    //To print boundary elements
    public static void printBoundaryElements(int[][]arr)
    {
       for(int i=0;i<arr.length;i++)
       {
        for(int j=0;j<arr[0].length;j++)
        {
            if(i==0 || i==arr.length-1 || j==0 ||j==arr[i].length-1)
            {
                System.out.print(arr[i][j]+" ");
            }
        }
        System.out.println();
       }
    }

    public static  void PrintCornerElements(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if((i==0 && j==0) || (i==0 && j==arr[i].length-1) || (i==arr.length-1 && j==0) || ( i==arr.length-1 && j==arr[i].length-1))
                {
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();  
        }
    }

    //Transpose matrix -> not inplace
    public static  void transposeOfMatrix(int[][]arr)
    {
        int newMatrix[][] = new int[arr.length][arr[0].length];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                newMatrix[j][i]=arr[i][j];
            }
        }
         //print transpose matrix
         System.out.println("Print matrix");

         for(int i=0;i<newMatrix.length;i++)
         {
            for(int j=0;j<newMatrix[0].length;j++)
            {
                System.out.print(newMatrix[i][j]+" ");
            }
            System.out.println();
         }
        }
 
     public static void main(String[] args) 
      {

       int [][]arr= {{3,5,9},{7,6,2},{4,8,1}};
       ReverseMatrix(arr);
       for(int i=0;i<arr.length;i++)
       {
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
       }

      //boundary elements
      System.out.println();
      printBoundaryElements(arr);

      System.out.println();
      PrintCornerElements(arr);

      System.out.println();
      transposeOfMatrix(arr);
      }

      
     
}
