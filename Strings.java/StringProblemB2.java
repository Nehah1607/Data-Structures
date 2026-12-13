public class StringProblemB2 
{
    //for char array
    public static  void largestChar()
    {
        char []name={'J','a','v','a'};
        char largest =name[0]; //name.charAt(0)
        for(int i=1;i<name.length;i++) //name.length()
        {
            if(name[i]>largest)
            {
                largest=name[i]; 
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println();
    }

    //replace vowels with *
    public static  void ReplaceVowel()
    {
        String name ="Java";
        String result="";
        for(int i=0;i<name.length();i++)
        {
            char ch = name.charAt(i);
            if((ch=='A' ||ch=='E'||ch=='I'||ch=='O' || ch=='U'||ch=='a' ||ch=='e'||ch=='i'||ch=='o' || ch=='u'))
            {
                result=result+'*';
            }
            else
            {
                result=result+ch;
            }
        }
    }

    //reverse char array
    public static void revCharArray()
    {
        char [] name ={'J','a','v','a'};
        int left =0;
        int right=name.length-1;
        while(left<right)
        {
            char temp =name[left];
            name[left]=name[right];
            name[right]=temp;
            left++;
            right--;
        }
        System.out.println("After swap:");
        for(char ch: name)
        {
            System.out.println(ch+" ");
        }
    }
    //reverse string
    public static void reverseString()
    {
        String name ="Java";
        String answer="";
        for(int i=0;i<name.length();i++)
        {
            answer =answer + name.charAt(i);
        }
        System.out.println("After:"+answer);
    }

    //length of last word-->leetcode 58
    public static void lengthOflastword()
    {
        String sentence ="Hello world";
        int count =0;
        int i=sentence.length()-1;

        //ignore trailing spaces
        while(i>=0 && sentence.charAt(i)==' ')
        {
            i--;
        }

        //count words
        while(i>=0 && sentence.charAt(i)!=' ')
        {
            count++;
            i--;
        }
    }

    // //leetcode 557 reverse words
    // public static void revewords()
    // {
    //     char[]sentence ={'L','e','t','\'','s',' ','c','o','d','e'};
    //     int start=0;

    //     for(int end = 0; end<sentence.length || sentence[end]==' ')
    //     {
    //     int left =start;
    //     int right =end-1;
    //     while(left<right)
    //     {

    //     }
    //     }
    // }

    //leetcode 2114
    public static void maxWords()
    {
        String [] sentences ={"I love java","Java is very easy","I love DSA"};
        int maxWords=0;
        for(int i=0;i<sentences.length;i++)
        {
            int word=1;
            for(int j=0;j<sentences[i].length();j++)
            {
                if (sentences[i].charAt(j)==' ')
                {
                    word++;
                }
            }

            if(word > maxWords)
            {
                maxWords=word;
            }
        }
        System.out.println("Max words"+maxWords);
        System.out.println();
    }

    public static void main(String[] args) 
    {
        largestChar();
    
        lengthOflastword();
        maxWords();
    }
}
