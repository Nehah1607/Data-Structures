public class BiggestNoAtEachPos 
{
    int[] getBiggerNumInArray(int[]nums1,int []nums2)
    {
        int [] result = new int[nums1.length];
        for(int i=0;i<nums1.length;i++)
        {
            // int index=0;
            if(nums1[i]>nums2[i])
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
        int[]nums1={4,9,2,7};
        int []nums2={6,3,8,7};
        BiggestNoAtEachPos obj = new BiggestNoAtEachPos();
        int[] finalResult=obj.getBiggerNumInArray(nums1,nums2);
        System.out.println("["+finalResult[0]+","+finalResult[1]+","+finalResult[2]+","+finalResult[3]+"]");
    }
}
