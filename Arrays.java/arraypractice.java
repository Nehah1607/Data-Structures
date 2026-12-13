class arraypractice
{
    // public void arrayPrinting(int[]a)
    // {
    //     for(int i=0; i<a.length;i++)
    //     {
    //         System.out.println(a[i]);
    //     }
    // }
    // public void  PrintFirstMidLast(int[]a)
    // {
    //     System.out.println("First:"+a[0]);
    //     System.out.println("Middle :"+a[a.length/2]);
    //     System.out.println("Last:"+a[a.length-1]);
    // }
    // public void lenthArray(int[]a)
    // {
    //     System.out.println("Length: "+a.length);
    //     System.out.println(a);
    // }
    public void modify(int[]a)
    {
     a[2]=100;
     int[]copy=a;
     for(int i=0;i<copy.length;i++)
     {
        System.out.println(copy[i]);
     }
     System.out.println();
     for(int i=0;i<a.length;i++)
     {
        System.out.println(a[i]);
     }
    }
    public static void main(String[] args) 
    {
        arraypractice obj = new arraypractice();
        int[]a={5,10,15,20,25,30};
        // obj.arrayPrinting(a);
        // obj.PrintFirstMidLast(a);
        // obj.lenthArray(a);
        obj.modify(a);
    }
}
