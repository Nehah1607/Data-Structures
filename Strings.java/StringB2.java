public class StringB2 
{
    //compare toIngnoreCase()-- explore and 

    //Searching methods

    //contains --check if the string contains another string
    //return type:boolean
    //used :search,check,domain name ,validation
    //syntax: string.contains("text")
    public static  void demoContains()
    {
        String sentence ="java python Cpp";
        System.out.println(sentence.contains("python"));
        System.out.println(sentence.contains("jagga"));
    }

    //trim() -- remove leading spaces and trailing spaces only
    //Does not remove spaces between words
    //return type:string
    //used: user input,reading file,database values
    public static  void demoTrim()
    {
        String name ="   java is powerful  ";
        System.out.println(name.trim());
    }

    //split()-- breaks a string into pieces(seperator is removed)
    //return type :string[]
    //used:csv files,sentence,name,tokenization
    public static void demoSplit()
    {
        String str ="java python c cpp";
        String[] words=str.split(" ");
        for(String word: words) //result is array so we need loop to print
        {
            System.out.print(word);
        }
        System.out.println();
    }

    //substring(begin index)-- returns characters from begin index till end
    public static void demoSubstring()
    {
        String str ="Programming";
        System.out.println(str.substring(3));
        System.out.println();
    }
 
    //substring(begin,end)--returns characters within the range
    public static void demoSubStringBeginEnd()
     {
        String str ="Programming";
        System.out.println(str.substring(3,7));
        System.out.println();
    }
    //indexOf()--retuens first occurence if found ,if not then returns -1
    //used: search ,parsing,validation
    public static void demoIndexOf()
    {
        String name ="Java";
        System.out.println(name.indexOf('v'));//2
    }
    //other indexOf methods--explore
    //lastIndexOf--all

    //valueOf() --converts primitive data into string
    //overload method
    //int ,double,float,long,boolean,char etc
    //used :Concatenation,display,file writing

    public static void demoValueOf()
    {
        int number =100;
        String str =String.valueOf(number);
        System.out.println(str);
        
    }

    //regular expressions:
    //dot -- everything except newline and only single chars
    //dot contains -letters,spcl chars,numbers etc except newline
    

    public static void demoMatches()
    {
        // String str ="9";
        String str ="ab";
        System.out.println(str.matches("."));
        System.out.println();
    }

    

    public static void main(String[] args) 
    {
        demoContains();
        demoTrim();
        demoSplit();
        demoSubstring();
        demoSubStringBeginEnd();
        demoIndexOf();
        demoValueOf();
        demoMatches();
    }
}
