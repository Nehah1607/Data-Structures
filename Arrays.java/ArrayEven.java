public class ArrayEven
{
    int even=0;
    void SumOfEven(int[]a)
    {
    for(int i=0;i<a.length;i++)
    {
        if(a[i]%2==0)
        {
            even+=a[i];
        }
    }
    System.out.println("sum of even number :"+even);
    }
    public static void main(String[] args) 
    {
        int[] a={5,2,10,30};
        ArrayEven obj = new ArrayEven();
        obj.SumOfEven(a);
    }
}
