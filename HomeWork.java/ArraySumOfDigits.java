public class ArraySumOfDigits 
{
    int[] getSumOfDigitsInArray(int []nums)
    {
        int[]result= new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            int n=nums[i];
            int sum=0;
            
            while(n>0)
            {
                int digit=n%10;
                sum+=digit;
                n=n/10;
            }
            result[i]=sum;
            
        }
        return result;
    }
    public static void main(String[] args) {
        int[]nums={123,45,9};
        ArraySumOfDigits obj =new ArraySumOfDigits();
        int[]FinalResult = obj.getSumOfDigitsInArray(nums);
        System.out.println("["+FinalResult[0]+","+FinalResult[1]+","+FinalResult[2]+"]");
    }
}
