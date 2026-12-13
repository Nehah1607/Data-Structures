public class jaggedArray 
{
    public static void MatrixMul(int[][]A,int[][]B)
    {
        int [][]result=new int[A.length][B[0].length];
        for(int i=0;i<A.length;i++)
        {
            for(int j=0;j<B[i].length;j++)
            {
                for(int k=0;k<B[0].length;k++)
                {
                   result[i][j]+=A[i][k]*B[k][j];

                }
            }
        }
        //print result
        System.out.println("Multiplication result");
        for(int i=0;i<result.length;i++)
        {
            for(int j=0;j<result[i].length;j++)
            {
                System.out.println(result[i][j]);
            }
        }
    }
    public static void main(String[] args) 
    {
       int[][]A={{1,2,3},{4,5,6}};
        
    }
}
