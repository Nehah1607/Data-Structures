//Decode compressed string
//input: a3b4c2
//out: string builder+parsing
//tc:
//sp:
public class DecodeCompressedString 
{
    public static void main(String[] args) 
    {
        testDecode("a3b4c2");
        testDecode("x1y5");
        testDecode("m2n3");
        testDecode("a12b123");

    }
    //test method
    public static  void testDecode(String input)
    {
        System.out.println("input:"+input);
        System.out.println("result:"+decode(input));
    }
    //logic
    public static String decode (String input)
    {
        StringBuilder answer = new StringBuilder();

        for(int i=0;i<input.length();i+=2)
        {
            //read chars
            char currentCharacter = input.charAt(i);//a

            //read digit
            int number =input.charAt(i+1)-'0';//a3b4c2 //parsing --conv one format to another

            //int number ='3'-'0'=3
            //int number= 51-48 =3

            //append
            for(int count =1;count<=number;count++)
            {
                answer.append(currentCharacter);
            }
        }
        return answer.toString();
    }
}
