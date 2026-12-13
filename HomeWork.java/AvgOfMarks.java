public class AvgOfMarks
{
  double getAvgOfMarks(int []marks)
  {
    if(marks==null||marks.length==0)
    {
      return  0;
    }
    int sum=0;
    int average=0;
    for(int i=0;i<marks.length;i++)
    {
      sum+=marks[i];
    }
    average =sum/marks.length;
    return  average;
  } 
  public static void main(String[] args) 
  {
    int []marks ={70,85,90,55};
    // int []marks={0,0,0,0};
    // int []marks={-3,-2,-6};
    // int []marks={ };
    // int []marks=null;
    // int[]marks ={6,-30,8,2,-5};
    // int []marks={5,5,5,5};
    AvgOfMarks obj = new AvgOfMarks();
    double result = obj.getAvgOfMarks(marks);
    System.out.println(result);
  }
}
