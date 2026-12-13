public class StringsB2 
{
    // take char as i/p
    // print this char
    // print ascii value of it
    public static void demo1(char ch)
    {
      System.out.println(ch);
      System.out.println((int)(ch));//67
    }

    //assign a ascii value to char 
    public static void demo2(char ch)
    {
      //char ch=65;
        System.out.println(ch); //A
    }

    //current and nxt char
    public static  void demo3()
    {
           char ch ='A';
           System.out.println(ch);
           ch++;
           System.out.println(ch);
    }

    //print char before B
    public static  void beforeB()
    {
           char ch ='B';
           System.out.println(ch);
           ch--;
           System.out.println(ch);
    }
    //upper case to lower case
    // public static void demo4()
    // {
    //     char ch ='A';
    //     System.out.println(ch);
    //     System.out.println((char)(ch+32));
    //     System.out.println();
    // }

    // public static void demo5()
    // {
    //     // char []temp = new char[5];
    //     char []temp ={'A','B'};

    //    for(int i=0;i<temp.length;i++) //without loop also we can print
    //    {
    //      System.out.println(temp[i]+" ");
    //    }
    // }

      //length
    // public  static  void demo6()
    // {
    //     char []temp={'A','B','C','D'};
    //     System.out.println(temp.length);
    // }

    // //demo ascii values stored chars
    // public static  void demo7()
    // {
    //     char [] temp={65,66,67,68};
    //     for(int i=0;i<temp.length;i++)
    //     {
    //         System.out.println(temp[i]+" ");
    //     }
    // }
    
    //partial intialization
    // public static  void demo8()
    // {
    //   char [] temp=new char[5];

    //   temp[0]='A';
    //   temp[1]='B';
    //   for(int i=0;i<temp.length;i++)
    //   {
    //     System.out.println(temp[i]+" ");
    //   }
    // }

    // public  static  void demo9()
    // {
    //     String name ="Neha";
    //     System.out.println(name);
    //     System.out.println(name.length());

    // }
    public static void main(String[] args) 
    {
        //char ch = 'A';
        char ch = 65;
        //   demo2(ch);
        //   demo3();
        //   demo4();
        //   demo5();
        //   demo6();
        //   demo7();
        //   demo8();
        //   demo9();
         beforeB();
    }
}
