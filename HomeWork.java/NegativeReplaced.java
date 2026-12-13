import java.util.Arrays;

public class NegativeReplaced 
{
   int[] NegativeReplacedBy0(int[]nums)
   {
    for(int i=0;i<nums.length;i++)
    {
        if (nums[i]<0)
        {
            nums[i]=0;
        }
    }
    return nums;
   }

   public static void main(String[] args) 
   {
    int []nums={5,-3,8,-1,0};
    NegativeReplaced obj=new NegativeReplaced();
    int[] finalResult = obj.NegativeReplacedBy0(nums);
    System.out.println(Arrays.toString(finalResult));
   }
    
}
