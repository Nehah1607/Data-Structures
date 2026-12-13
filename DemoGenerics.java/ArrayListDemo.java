import java.util.ArrayList;

public class ArrayListDemo 
{
    public static void main(String[] args) 
    {
        ArrayList<String>batch2=new ArrayList<>();
        batch2.add("Neha");
        batch2.add("sahana");
        batch2.add("Amrutha");
        batch2.add("sneha");
        batch2.addFirst("priya");
        batch2.addLast("keerthi");

        for(int i=0;i<batch2.size();i++)
        {
            String name = batch2.get(i);
            System.out.println(name+" "+name.length());
        }

        batch2.removeFirst();
        batch2.removeLast();

        System.out.println("After remove action");
        for(int i=0;i<batch2.size();i++)
        {
            String name = batch2.get(i);
            System.out.println(name+" "+name.length());
        }
        if(batch2.contains("neha"))
        {
            System.out.println("neha is in batch 2");
        }

    }
}
