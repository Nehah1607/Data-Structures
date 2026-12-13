public class ExampleBool 
{
    public static boolean ReturnTrue()
    {
        boolean found=true;
        return  found;
    }

    public static boolean isPositive()
    {
        int num=10;
        if(num>0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static boolean isEven()
    {
        int num=15;
        if(num%2==0)
        {
            return true;
        }
        return  false;
    }
    public static boolean greaterThan()
    {
        int num=150;
        return num>100;
    }

    public static boolean isPresent()
    {
        char [] ch={'p','r','o','g','r','a','m'};
        char key='z';
        boolean found=false;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]==key)
            {
                found=true;
                break;
            }
        }
        return found;
    }
}
