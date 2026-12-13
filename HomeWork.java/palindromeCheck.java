public class palindromeCheck 
{
    int getCountOfPalindromeNo(int[]nums)
    {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            int n= nums[i];
            int originalNo=n;
            int rev=0;
            
            while(n>0)
            {
                int lastDigit=n%10;
                rev=rev*10+lastDigit;
                n=n/10;
            }
            if (originalNo==rev)
            {
                count+=1;
            }
           
        }
         return  count;

        
    }
    public static void main(String[] args) 
    {
        int[] nums={121,45,7,1331,80};
        palindromeCheck obj = new palindromeCheck();
        System.out.println(obj.getCountOfPalindromeNo(nums));
        
    }
}
