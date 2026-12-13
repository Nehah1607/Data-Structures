//problem:LeetCode 125--Valid palindrome
//Approch 1: Reverse String
//class used :string builder
//Reason :Less objects and there is direct method to reverse in String Builder
//Time comp: 0(n)
//space comp:0(n)

public class IsPalindromApproch1 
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
    //Test one String
    public static  void  testPalindrome(String input)
    {
        boolean answer =isPalindrome(input);

        System.out.println("Input "+input);
         System.out.println("Output "+answer);
    }
    public static boolean isPalindrome(String input)
    {
        //step 1 -- convert everything to lower case
        input= input.toLowerCase();

        //step 2 --keep only leteerts and digitd
        //ignore -spaces,commas,full stop,colon etc

        String cleaned ="";

        for (int i=0;i<input.length();i++)
        {
           char currentCharcter = input.charAt(i);
           if(Character.isLetterOrDigit(currentCharcter))
           {
            cleaned = cleaned + currentCharcter; //cleaned ="A"
           }
        }
        //Reverse
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed = builder.reverse().toString();

        return cleaned.equals(reversed);
    }
}
