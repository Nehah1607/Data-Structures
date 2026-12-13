public class AverageOfEachArray 
{
    int [] getAvgOfEachArray(int[] array1,int[] array2,int[] array3)
    {
        int sum1=0;
        int sum2=0;
        int sum3=0;
        int avg1=0;
        int avg2=0;
        int avg3=0;

        for(int i=0;i<array1.length;i++)
        {
           sum1+= array1[i];
        }
        avg1=sum1/array1.length;
        for(int i=0;i<array2.length;i++)
        {
           sum2+= array2[i];
        }
        avg2=sum2/array2.length;
        for(int i=0;i<array3.length;i++)
        {
           sum3+= array3[i];
        }
        avg3=sum3/array3.length;
        return new int[]{avg1,avg2,avg3};
    }
    public static void main(String[] args) 
    {
        int[] array1={10,20,30};
        int[] array2={5,15};
        int[] array3={8,8,8,8};
        AverageOfEachArray obj= new AverageOfEachArray();
        int[]result=obj.getAvgOfEachArray(array1,array2,array3);
        System.out.println("["+result[0]+","+result[1]+","+result[2]+"]");
    }
}
