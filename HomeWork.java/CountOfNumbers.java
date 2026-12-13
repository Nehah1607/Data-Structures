public class CountOfNumbers 
{
    int findCountOfNumber(int[]nums)
    {
        if (nums==null ||nums.length==0)
        {
                return 0;

        }
        int count =0;
        for(int i=0;i<nums.length;i++)
        {
            if ((nums[i]%3==0) && (nums[i]%5==0))
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        int []nums={15,9,30,10,45,7};
        // int []nums = {50,9,30,10,27,21,18};
        // int []nums = { };
        // int []nums={-60,-55,-18,0};
        // int []nums={3,3,3,3};
        // int []nums={0,0,0,0};
        // int []nums=null;
        //int  []nums={3,2,1,4};
        //int  []nums={90,-21,16,-18};

        CountOfNumbers obj = new CountOfNumbers();
        int result = obj.findCountOfNumber(nums);
        System.out.println(result);

    }
}   
