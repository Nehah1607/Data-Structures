public class StudentsMarks 
{
    int CountPassed(int[]marks)
    {
        if (marks==null ||marks.length==0)
        {
            return 0;
        }
        int count=0;
        for(int i=0;i<marks.length;i++)
        {
            if (marks[i]>=35)
            {
                count+=1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int []marks={90,82,72,30,6};
        //test cases
        //int []marks={};
        //int marks={-60,-3,-12,-15};
        //int marks={1,2,3,4,5};
        //int []marks=null;
        //int []marks={0,0,0,0};
        //int []marks={90,89,88,87}
        //int []marks={12}

        StudentsMarks obj = new StudentsMarks();
        int result = obj.CountPassed(marks);
        System.out.println(result);
    }
}
