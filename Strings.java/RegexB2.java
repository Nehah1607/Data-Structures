public class RegexB2 
{
    public static void main(String[] args) 
    {
        // String str ="a";
        // // String str ="av";

        // System.out.println(str.matches(".")); //true

        // System.out.println( str.matches("[abc]"));//true

        // System.out.println(str.matches("[abc][vz]"));//false

        // System.out.println(str.matches("[^abc]"));//false

        // System.out.println(str.matches("[a-z1-7]")); //true

        // System.out.println(str.matches("A/B")); //false

        // System.out.println(str.matches("XZ")); //false

        String email="nehajain@gmail.com";
        int i=email.indexOf('@');
        String username=email.substring(0,i);
        String domainName =email.substring(i,email.length());
        System.out.println("username: "+username);
        System.out.println("domainName: "+domainName);

        String binary="10100110";
        boolean str1=binary.matches("[0-1]+");
        if(str1==true)
        {
            System.out.println("it is binary");
        }
        else
        {
            System.out.println("not binary");
        }
    }
}
