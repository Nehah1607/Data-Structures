public class TemperatureOfWeeks {
    int getNumberOfDaysHotter(int[]temperatures)
    {
        if (temperatures==null||temperatures.length==0)
        {
            return 0;
        }
        int days =0;
        for(int i =0;i<temperatures.length-1;i++)
        {
            if (temperatures[i]<temperatures[i+1])
            {
                days+=1;
            }
        }
        return days;
    }

    public static void main(String[] args)
    {
        int []temperatures={30,32,31,35,36,34,37};
        // int []temperatures={60,10,32,-30};
        // int []temperatures={100};
        // int []temperatures={1,1,1,1};
        // int []temperatures={ };
        // int []temperatures={-56,-36,-2,-80};
        // int []temperatures={36,10,6,90};
        // int []temperatures=null;
        // int []temperatures={-45,78,34,-51};
        // int []temperatures={0,0,0,0};

        TemperatureOfWeeks obj=new TemperatureOfWeeks();
        int result =obj.getNumberOfDaysHotter(temperatures);
        System.out.println(result);
    }
}
