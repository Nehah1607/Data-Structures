public class MetaCharsQuantifiers 
{
    public static void main(String[] args) 
    {
        checkDigits();
        checkword();
        CheckNonDigit();
        checkSpace();
        checkNonSpace();
        checkNonWord();
        starQuant();
    }

    //1)\d -- matches one digit
    public static void checkDigits()
    {
        String str ="8";
        System.out.println(str.matches("\\d"));//extra var alli store agide --true
        System.out.println("A".matches("\\d"));//directly--false
    }

    //2) \w -- matches one word character
    //equal to -- a-z, 0-9 ,A-Z,underscore
    public static void checkword()
    {
        System.out.println("A".matches("\\w"));//true
        System.out.println("9".matches("\\w"));//true
        System.out.println("@".matches("\\w"));//false
        System.out.println("_".matches("\\w"));//true
        System.out.println(" ".matches("\\w"));//false
        System.out.println();
    }

    //3) \D -- matches anything except digits
    public static void CheckNonDigit()
    {

        System.out.println("A".matches("\\D"));//true
        System.out.println("5".matches("\\D"));//false
        System.out.println(" ".matches("\\D")); //true
    }
    //4) \s --Matches one white space
    public static void checkSpace()
    {
        System.out.println(" ".matches("\\s"));//true
        System.out.println("A".matches("\\s"));//false
        System.out.println("@".matches("\\s"));
    }

    //5)\S -- Matches any non white space
    public static void checkNonSpace()
    {
        System.out.println("A".matches("\\S"));
        System.out.println(" ".matches("\\S"));
        System.out.println("".matches("\\S"));
    }


    //6) \W -- matches spl chars(non word chars)
    public static void checkNonWord()
    {
        System.out.println("@".matches("\\W"));//true
        System.out.println("#".matches("\\W"));//true
        System.out.println("A".matches("\\W"));//false
    }

    //Quantifier methods
    //1)star operator
    public static void starQuant()
    {
        String s1="ababbaaac";
        String s2="";
        String s3="abc7";

        System.out.println(s1.matches("[abc]*"));
        System.out.println(s2.matches("[abc]*"));//true --zero or more
        System.out.println(s3.matches("[abc]*"));
    }

    //2)plus operator
    public static void plusQuant()
    {
        String s1="abc";
        String s2="";
        String s3="aaabbb";

        System.out.println(s1.matches("[abc]+"));//true
        System.out.println(s2.matches("[abc]+"));//false -- one or more
        System.out.println(s3.matches("[abc]+"));//true
    }
    //exact count - {count}
    public static void checkExactCount()
    {
        String s1="abc";
        String s2="";
        String s3="abcd";

        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s2.matches("[abc]{3}"));
        System.out.println(s3.matches("[abc]{3}"));

    }
    //{min,max}
    public static void minMaxQuant()
    {
        String s1="abccba";
        String s2="ab";
        String s3="abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));
        System.out.println(s2.matches("[abc]{3,7}"));
        System.out.println(s3.matches("[abc]{3,7}"));

    }

    //? --0 or 1
    public static void qstnMarkQuant()
    {
        String s1 ="ac";
        String s2 ="abc";
        String s3 ="abbc";

        System.out.println(s1.matches("ab?c"));
        System.out.println(s1.matches("ab?c"));
        System.out.println(s1.matches("abb?c"));
    }
}
