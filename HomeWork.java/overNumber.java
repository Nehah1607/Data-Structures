public class overNumber 
{
    int getMaxOverNo(int []runs)
    {
        int maxOver=0;
        for(int i=0;i<runs.length;i++)
        {
           if (runs[i]>maxOver)
           {
             maxOver=i;
           }
        }
        return maxOver;
    }

    public static void main(String[] args) 
    {
        int[]runs={6,12,4,15,9};
        overNumber obj= new overNumber();
        int result = obj.getMaxOverNo(runs);
        System.out.println(result);
    }
}
