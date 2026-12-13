public class ReplacedArray
{

    int[] ReplacedArrayByBiggerNo(int[]nums1,int []nums2)
    {
        int []result= new int[nums1.length];
        for(int i=0;i<nums1.length;i++)
        {
           if (nums1[i]>nums2[i])
           {
            result[i]=nums1[i];
           }
           else
           {
            result[i]=nums2[i];
           }
        }
        return result;  
    }

    public static void main(String[] args)
    {
        int []nums1 ={4,9,2,7};
        int []nums2 ={6,3,8,7};
        ReplacedArray obj =new ReplacedArray();
        int[]finalResult = obj.ReplacedArrayByBiggerNo(nums1, nums2);
        System.out.println("["+finalResult[0]+","+finalResult[1]+","+finalResult[2]+","+finalResult[3]+"]");
    }
}
