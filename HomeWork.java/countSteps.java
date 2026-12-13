public class countSteps 
{
    int[] countStepsAndBestStep(int[]steps)
    {   
        if (steps==null || steps.length==0)
        {
            return new int[] {0,0};
        }
        int days =0;
        int BestSteps=steps[0];
        for(int i=0;i<steps.length;i++)
        {
            if(steps[i]>10000)
            {
             days+=1;
            }
            if (steps[i]>BestSteps)
            {
                BestSteps=steps[i];
            }
        }
        return new int[]{days,BestSteps};
    }
    public static void main(String[] args) 
    {
        int []steps={8000,12000,10500,9000,15000};
        //int []steps ={0,0,0,0};
        //int []steps ={15000,12800,6000,60};
        //int []steps ={ };
        //int []steps =null;
        //int []steps ={-600,8000,-11200,60000};
        //int []steps ={10000};
        //int []steps ={60,80,60,80};

        countSteps obj =new countSteps();
        int []result =obj.countStepsAndBestStep(steps);
        System.out.println("["+result[0]+","+result[1]+"]");
    }
}
