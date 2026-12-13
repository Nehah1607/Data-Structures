public class Arrayproblem1 
{
    public static int[] getArrayWithUniqueValue(int[]nums)
    {
        for(int i=0;i<nums.length-1;i++)
        {
          if (nums[i]==nums[i+1])
          {
             nums[i+1]=0;
          }
        }

        //move zeros
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]==0)
            {
            int temp = nums[i];
            nums[i] = nums[i+1];
            nums[i+1] = temp;
            }
        }
        return nums;
    }

    public static void main(String[] args) 
    {
        // int []nums={1,2,2,3,3};
        int []nums={-2,-2,0,3,3};
        Arrayproblem1 obj = new Arrayproblem1();
        obj.getArrayWithUniqueValue(nums);
        for(int i=0;i<nums.length;i++)
        {
            System.out.print(nums[i]+" ");
        }
    }
}
