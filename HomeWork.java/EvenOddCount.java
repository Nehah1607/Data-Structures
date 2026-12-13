public class EvenOddCount {
     int [] getEvenOddCount(int[]nums)
    {
        if (nums==null || nums.length==0)
        {
            return new int[]{0,0};
        }
        int evenCount = 0;
        int oddCount = 0;
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]%2==0)
            {
              evenCount++;
            }
            else
            {
              oddCount++;
            }
        }
        return  new int[]{oddCount,evenCount};
    }
    public static void main(String[] args) 
    {
        int []nums={3,8,5,12,7};
        // int []nums={0,0,0,0};
        // int []nums ={-1,-6,-8,12};
        // int []nums ={ };
        // int []nums ={-10};
        // int []nums ={1,2,1,2,1,2};
        // int []nums ={8,8,8,8};
        // int []nums =null;
        // int []nums ={-3,10,-12,0};

        EvenOddCount obj = new EvenOddCount();
        int[] result = obj.getEvenOddCount(nums);
        System.out.println("["+result[0]+","+result[1]+"]");
    }
}

