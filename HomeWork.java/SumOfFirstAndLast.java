public class SumOfFirstAndLast 
{
    int getSumOfFirstAndLast(int[]nums)
    {
        int sum=0;
        int firstNo=nums[0];
        int secondNo=nums.length;
        sum=firstNo+secondNo;
        return  sum;
    }
    public static void main(String[] args) 
    {
        int []nums ={7,3,9,4};
        SumOfFirstAndLast obj=new SumOfFirstAndLast();
        int result=obj.getSumOfFirstAndLast(nums);
        System.out.println(result);
    }
}
