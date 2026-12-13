public class String2 
{
    //count vowels
    public static void countVowels()
    {
     char [] name={'N','E','H','A'};
     int vowelCount=0;
     for(int i=0;i<name.length;i++)
     {
        char ch =name[i];
        if(ch=='A'|| ch=='E' ||ch=='I'||ch=='O'||ch=='U' || ch=='a'|| ch=='e' ||ch=='i'||ch=='o'||ch=='u' )
        {
            vowelCount+=1;
        }
     }
     System.out.println("vowel count: "+vowelCount);
     System.out.println();
    }

    //count vowels for string
    public static void VowelsCountString()
    {
     String name="NEHA";
     int vowelCount=0;
     for(int i=0;i<name.length();i++)
     {
        char ch =name.charAt(i);
        if(ch=='A'|| ch=='E' ||ch=='I'||ch=='O'||ch=='U' || ch=='a'|| ch=='e' ||ch=='i'||ch=='o'||ch=='u' )
        {
            vowelCount+=1;
        }
     }
     System.out.println("vowel count in String: "+vowelCount);
     System.out.println();
    }

    //count uppercase letters in char array,String
    public static void CountUpperCase()
    {
        
        char [] name ={'N','e','H','A'};  //String name ="NeHA"
        int Count=0;
        for(int i=0;i<name.length;i++) //name.length()
        {
           
            if (name[i]>='A' && name[i]<='Z')
            {
                Count++;
            }
        }
        System.out.println("upper case letters are: "+Count);
        System.out.println();
    }

    //count digits in string
    public static void CoutDigits()
    {
        String name="A1B2C3";
        int count=0;
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)>='0' && name.charAt(i)<='9')
            {
                count++;
            }
        }
        System.out.println("digit count: "+count);
        System.out.println();
    }
    //for char array
    public static void CoutDigitsInCharArray()
    {
        char [] temp={'A', '1','B','2','C','3'};
        int count=0;
        for(int i=0;i<temp.length;i++)
        {
            if(temp[i]>='0' && temp[i]<='9')
            {
                count++;
            }
        }
        System.out.println("digit count in char Array : "+count);
        System.out.println();
    }

    public static  void countSplChars()
    {
        String temp ="A1@B#2C$3";
        int count =0;
        for(int i=0;i<temp.length();i++)
        {
            char ch =temp.charAt(i);
            if(!((ch >='A' && ch <='Z') ||
              (ch>='a' && ch<='z') ||
              (ch>='0' && ch <='9')))
              {
                count++;
              }
        }
        System.out.println("Special chars: "+count);
        System.out.println();
    }

    public static void main(String[] args) 
    {
        
        countVowels();
        VowelsCountString();
        CountUpperCase();
        CoutDigits();
        CoutDigitsInCharArray();
        countSplChars();

    }
}
