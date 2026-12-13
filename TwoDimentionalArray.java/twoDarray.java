public class twoDarray 
{
    public  static void printMatrix(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    // //print address of matrix
    // public static  void PrintAdress(int[][]arr)
    // {
    //     System.out.println(arr);
    // }
    
    // //Print row address
    //     public static void PrintRowAddress(int[][]arr)
    //     {
    //         for(int i=0;i<arr.length;i++)
    //         {
    //             System.out.println("Row "+ i +" Address"+arr[i]);
    //         }
    //     }
    
    // //print row count
    // public static  void PrintRowCount(int[][]arr)
    // {
    //     System.out.println("Row count: "+arr.length);
    // }


    // //print Column count
    // public static void  PrintColCount(int [][]arr)
    // {
    //     System.out.println("Col count: "+arr[0].length);
    // }


    //print first row
    public static  void printFirstRow(int[][]arr)
    {
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[0][j]+" ");
        }
    }

    //print first column
    public  static void printFirstCol(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][0]);
        }
    }
    
    //print last row
    public  static void printLastRow(int[][]arr)
    {
        int i = arr.length-1;
        for(int j=0 ;j<arr[i].length;j++)
        {
             System.out.print(arr[j][j]+ " ");
        }
        System.out.println();
    }


    //print last col
    public  static void printLastCol(int[][]arr)
    {
        int j=arr[0].length-1;
        for(int i=0;i<arr[j].length;i++)
        {
            System.out.println(arr[i][j]);
        }
        System.out.println();
    }

    //main diagonal 
    public static void printDiagonal(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
                System.out.print(arr[i][i]+" ");
        }
    }

    //secondary diagonal
    public static void printSec(int[][]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][arr.length-1-i]);
        }
    }

   public static void main(String[] args) 
   {
     int [][]arr={{3,5,9},{7,6,2},{4,8,1}};
     System.out.println("Matrix");

    //print matrix
    //  printMatrix(arr);

    //  //print address of the matrix
    //  System.out.println();

    //print address of row
    //  PrintAdress(arr);
    //  System.out.println();

    //  //print row address
    //  PrintRowAddress(arr);

    //  //print row count
    //  PrintRowCount(arr);

    //  //print col count
    //  PrintColCount(arr);

    //  //print first row
    //  printFirstRow(arr);

    //  //print first col
    //  printFirstCol(arr);

    //  //print last row
    //  printLastRow(arr);

     //print last col
    //  printLastCol(arr);

    printDiagonal(arr);
    System.out.println();
    printSec(arr);


    }
}
