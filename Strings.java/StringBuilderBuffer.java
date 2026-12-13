public class StringBuilderBuffer 
{
    public static void main(String[] args) 
    {
        dempAppend();
        demoInsert();
        demoDelete();
        demoReplace();
        demoCapacity();
        demoSetCharAt();
        demosetLength();
        demoStringBufferMethod();
    }

    //append()-- adds  text to the end
    public static void dempAppend()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb);
    }

    //insert()
    public static void demoInsert()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.insert(1,"a");
        System.out.println(sb); 
    }
    //delete()
    public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java programming");
        sb.delete(4, 16);
        System.out.println(sb);
    }
    //replace()
    public static  void demoReplace()
    {
        
        StringBuilder sb = new StringBuilder("Java programming");
        sb.replace(0, 4,"python");
        System.out.println(sb);
    }
    //reverse()
    public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Java programming");
        sb.reverse();
        System.out.println(sb);
    }
    //capacity()
    public static void demoCapacity()
    {
        StringBuilder sb = new StringBuilder("Java");
       
        System.out.println(sb.capacity());
    }
    //ensureCapacity() ---explore and write code
    //setCharAt()
    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.setCharAt(0, 'k');
        System.out.println(sb);
    }
    // setLength
    public static void demosetLength()
    {
         StringBuilder sb = new StringBuilder("programming");
         sb.setLength(7);
         System.out.println(sb);
    }

    //substring()--- explore and write code
    //toString()
    //String buffer -- samae methods are available in string buffer too.
    //Difference -- thread safe(Synchronized)

    public static void demoStringBufferMethod()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.append("programming");
        sb.reverse(); //reversed after appending

        //implement other methods here
        System.out.println(sb);
    }
}

