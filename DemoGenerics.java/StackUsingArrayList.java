
public class StackUsingArrayList 
{
    public int missingNumber(int[] nums) 
    {
        int n = 0;

        for(int i = 0; i <= nums.length; i++)
        {
            int count = 0;

            for(int j = 0; j < nums.length; j++)
            {
                if(nums[j] == i)
                {
                    count++;
                    break;
                }
            }

            if(count == 0)
            {
                n = i;
                break;
            }
        }

        return n;
    }



    public  void main(String[] args) 
    {
        int nums[] = {0,1};
        int res = missingNumber(nums);
        System.out.println(res);
    }
}

