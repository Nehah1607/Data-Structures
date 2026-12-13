public class SumOfPosition 
{
    int SumOfNumbers(int[]nums)
    {
        if (nums==null||nums.length==0)
        {
            return 0;
        }
        int sum =0;
        for(int i=0;i<nums.length;i++)
        {
            if (i%2==0)
            {
              sum+=nums[i];
            }
        }
        return sum;

    }
    public static void main(String[] args) 
    {
        int []nums={10,3,20,7,30};
        // int []nums={60,30,20,2};
        // int []nums={0,0,0,0,0};
        // int []nums={ };
        // int []nums=null;
        // int []nums={1,2,3,4,5};
        // int []nums={-10,-13,-11};
        // int []nums={15};
        // int []nums={6,-3,18,-56};
        
        SumOfPosition obj =new SumOfPosition();
        int result =obj.SumOfNumbers(nums);
        System.out.println(result); 
    }
}
