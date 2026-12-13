public class DifferenceOfLargeSmall 
{
  int  differenceLargestSmallest(int []nums)
  {
    if (nums==null || nums.length==0)
    {
      return 0;
    }
    int difference=0;
    int largest=nums[0];
    int smallest =nums[0];
    for(int i=0;i<nums.length;i++)
    {
      if (nums[i]>largest)
      {
        largest=nums[i];
      }
      else if(nums[i]<smallest)
      {
        smallest=nums[i];
      }
    }
    difference=largest-smallest;
    return difference;
  }

  public static void main(String[] args) 
  {
    int[]nums={14,3,27,9};
    // int []nums={ };
    // int []nums=null;
    // int []nums={6,50,100,88};
    // int []nums={1,1,1,1};
    // int []nums={0,0,0,0};
    // int []nums ={-30,-6,-22};
    // int []nums={3,6,3,6,3};
    // int []nums={10,11,12,13,14};
    // int []nums={-31,-30,-29,-28};
    // int []nums ={12};

    DifferenceOfLargeSmall obj = new DifferenceOfLargeSmall();
    int result = obj.differenceLargestSmallest(nums);
    System.out.println(result);
  } 
}
