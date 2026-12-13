public class stringMethods 
{
    //string Inbuilt methods

    //toCharArray()
    //conv string into Array4
    //Need : as strings are immutable we were in need to conv to char array
    //Syntax:char[]arr=str.toCharArray();
    public static void demoToCharArray()
    {
        String name ="Algo";
        char [] arr=name.toCharArray();
        System.out.println("Original:+name");
        System.out.println("char array:");
        for(char ch :arr)
        {
            System.out.println(ch+" ");
        }
        System.out.println();
    }
    //equals()-- compares two strings exact equality
    //actually equals compare the contents
    //syntax:str1.equals(str2)--str1=java,str2=java
    //equals see even case sensitivity letters too
    public static void demoEquals()
    {
        String str1="Java";
        String str2="Java";
        String str3="java";
        
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));

        System.out.println();
    }

    //equalsIgnoreCase() --compares two strings but wont consider case sensitivity letter
    //upper case and lower case letters are treated as equal
    //syntax:str1.
{

}
    //compareTo--compares string lexicographically
    //returns: 0--if string are equal
    //<0--if first string comes bfr  second
    //>0--if first string comes after second
    //comparision is based on unicode values
    //syntax: str1.compareTo(str2)
    public static void demoCompareTo()
    {
         String str1= "Apple";
         String str2= "Banana";
         String str3= "Appple";
         String str4= "App";
    }
}
