public class MyArrayLevel1 {
    
    //method-1 :print all elements --> Traversing an array
    void PrinteElements(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }

    }
    //Method 2 :print First , middle and last --> index based access
    void  printFirstMidLast(int[]arr)
    {
        System.out.println("First:"+arr[0]);
        
        System.out.println("middle:"+arr[arr.length/2]);
        System.out.println("Last:"+arr[arr.length-1]);
    }
    
    //method 3 :print lenth of array
    void PrintLength(int[]arr)
    {   System.out.println("Length and address");
        System.out.println(arr.length);
        System.out.println(arr);
    }

    //method 4:Modify third element --> update array
    void modifyArray(int[]arr) //10 20 100 
    {
        arr[2]=100;
        System.out.println("After modifying");
        for(int i =0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }

    //method 5 :Demo of reference copy
    void referenceCopy(int[]arr)
    {
        int[] copy = arr;
        System.out.println("Before");

        for(int i=0;i<arr.length ;i++)
        {
            System.out.println(arr[i]);
        }

        copy[0]=100;
        System.out.println("after");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }

    }

    //method 6 :Different type of arrays
    void differentTypeArray(int[]numbers,double[]salaries,char[]grades,boolean[]status,String[]names)
    {
        System.out.println("Integer array");
        for (int i=0;i<numbers.length;i++)
            {
                System.out.println(numbers[i]);
            }
        System.out.println("double array");
        {
            for(int i=0;i<=salaries.length;i++)
            {
                System.out.println(salaries[i]);
            }
        System.out.println("character array");
        {
            for(int i=0;i<=grades.length;i++)
            {
                System.out.println(grades[i]);
            }
        }
        System.out.println("Boolean array");
        {
        for(int i=0;i<=salaries.length;i++)
            {
                System.out.println(salaries[i]);
            }
        }
        System.out.println("String array");
        for(int i=0;i<=names.length;i++)
        
            {
                System.out.println(names[i]);
            }
        }

    } 
    
    
    // method 7:Empty array
    void emptyArray(int[] a)
    {   
        System.out.println("Empty");
        System.out.println("Length"+a.length);
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }

    void nullArray(int[] b)
    {
        System.out.println(b);
    }

    public static void main(String[] args) 
    {
        MyArrayLevel1 obj =new MyArrayLevel1();
        int[] arr ={10,20,30,40};

        //method 1
        obj.PrinteElements(arr);
        
        //method 2
        obj.printFirstMidLast(arr);

        //method 3
        obj.PrintLength(arr);

        //method 4
        obj.modifyArray(arr);

        //method 5
        obj.referenceCopy(arr);

        // method 6
        int[] numbers={11,12,13};
        double[] salaries={25000,30000.75};
        char[]grades={'A','B','C'};
        boolean[] status={true,false,true};
        String[]names={"Ram","Mohan","Latha"};
        obj.differentTypeArray(numbers, salaries, grades, status, names);

        //method 7
        int []a ={};
        obj.emptyArray(a);

        //method 8
        int[]b =null;
        obj.nullArray(b);
        
    }   
}
