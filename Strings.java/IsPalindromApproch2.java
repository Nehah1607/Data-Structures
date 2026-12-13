//problem :Leetcode 125
//Approch 2 :BUILD CLEAN STRING USING STRING BUILDER
//Whats new =Avoid creating multiple string objects while cleaning
//time comp -- 0(n)
//Space comp -- 0(n)
public class IsPalindromApproch2 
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
    public static  void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("Input:"+input);
        System.out.println("output:"+answer);

    }
    public static boolean isPalindrome(String input) 
    {
        input =input.toLowerCase();

        StringBuilder cleaned = new StringBuilder();

        for(int i=0;i<input.length();i++)
        {
            char currentCharacter =input.charAt(i);
            if(Character.isLetterOrDigit(currentCharacter))
            {
                cleaned.append(currentCharacter);
            }
        }
        //reverse
        StringBuilder  reverseBuilder = new StringBuilder(cleaned);
        reverseBuilder.reverse();

        //compare both string
        return  cleaned.toString().equals(reverseBuilder.toString());
    }
    
}
