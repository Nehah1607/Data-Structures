 public class OddNoDoubledEvenNoHavled 
{
    int[] modifyArray(int[]nums)
    {
        if (nums==null||nums.length==0)
        {
            return new int[]{0,0};
        }
        int[]result=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]%2==0)
            {
                result[j]=nums[i]/2;
                j++;
            }
            else
            {
               result[j]=nums[i]*2;
               j++;
            }
        }
        return result;
    }
    public static void main(String[] args) 
    {
        int[]nums={4,7,10,3};
        //int[] nums={30,6,76,9};
        //int[] nums={ };
        //int nums={-6,-32,-7,-9};
        //int nums={0,0,0,0};
        //int nums={-36,-46,24,16};
        //int nums={-100,-200,-300};
        //int nums={101};
        //int []nums=null;
        //int []nums={-111};

        OddNoDoubledEvenNoHavled obj= new OddNoDoubledEvenNoHavled();
        int []finalResult=obj.modifyArray(nums);
        System.out.println("["+finalResult[0]+","+finalResult[1]+","+finalResult[2]+","+finalResult[3]+"]");
        // System.out.println(Arrays.toString(finalResult));
    }
}

