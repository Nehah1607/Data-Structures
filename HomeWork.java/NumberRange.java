import java.util.Arrays;

public class NumberRange 
{
    int[] filterNumberInRange(int[]nums)
    {
        if (nums==null||nums.length==0)
        {
            return new int[]{0,0};
        }
        int count =0;
        for(int i=0;i<nums.length;i++)
        {
          if(nums[i]>50 && nums[i]<100)
          {
              count =count+1;
          }
        }
        int j=0;
        int i=0;
        int result[] =new int[count];
        for(i=0;i<nums.length;i++)
        {
            if(nums[i]>50 && nums[i]<100)
            {
              result[j]=nums[i];
              j++;
            }
        }
        return result;
    }
    public static void main(String[] args) 
    {
        int []nums={45,67,100,52,99,120,50};
        // int []nums={};
        //int  []nums=null;
        // int []nums={6,22,10,50};
        // int []nums={-10};
        // int []nums={3,3,3,3};
        // int []nums={60,72,89,6};
        // int []nums={-88,-60,-30};
        NumberRange obj = new NumberRange();
        int []FinalResult = obj.filterNumberInRange(nums);
        System.out.println(Arrays.toString(FinalResult));
    }
}
