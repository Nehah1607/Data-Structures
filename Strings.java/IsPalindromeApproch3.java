//problem :Leetcode 125
//Approch 3: use string and two pointers
//two pointers because only traversal is required
//TC:0(n)
//SP:0(n)
public class IsPalindromeApproch3 
{
    public static void main(String[] args) 
    {
        testPalindrome ("Madam");
        testPalindrome("madam");
        testPalindrome("12321");
        testPalindrome("hello");
        testPalindrome("A man, a plan, a canal: Panama");
        testPalindrome("race a car");
        testPalindrome("A1@1a");
    }
    //test one string
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("input:"+input);
        System.out.println("output:"+answer);
    }

    //logic
    public static boolean isPalindrome(String input)
    {
        input = input.toLowerCase();
        int left =0;
        int right =input.length()-1;

        while(left<right)
        {
            //ignore spl chars from left
            while(left<right && !Character.isLetterOrDigit(input.charAt(left)) )
            {
             left++;
            }
            //ignore spl chars from right
            while(left<right && !Character.isLetterOrDigit(input.charAt(right)) )
            {
                right--;
            }
            //compare character
           if(input.charAt(left)!=input.charAt(right))
           {
              return false;
           }
            //move both
            left++;
            right--;
        }
        
      return true;  
    }
    
}
