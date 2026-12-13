import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class MutualFriends 
{
    public static void main(String[] args) 
    {
        ArrayList<String>list1= new ArrayList<String>();
        ArrayList<String>list2= new ArrayList<String>();

        list1.add("Neha");
        list1.add("sahana");
        list1.add("Sneha");
        list1.add("Amrutha");
        System.out.println(list1);

        list2.add("Anju");
        list2.add("Ranju");
        list2.add("Neha");
        list2.add("Sneha");
        System.out.println(list2);

        ArrayList<String>mutualFriends = getMutualFriends(list1,list2);
        System.out.println(mutualFriends);

        System.out.println("version 2");
        ArrayList<String>mutualFriendsV2 = getMutualFriends(list1,list2);
        System.out.println(mutualFriendsV2);

        System.out.println("Fast");
        ArrayList<String>mutualFriendsFast = getMutualFriends(list1,list2);
        System.out.println(mutualFriendsFast);

        System.out.println("FastV2");
        ArrayList<String>mutualFriendsFastV2 = getMutualFriends(list1,list2);
        System.out.println(mutualFriendsFastV2);
    }

       public static ArrayList<String>getMutualFriends(ArrayList<String>friendList1,
        ArrayList<String>friendList2)
        {
            ArrayList<String>mutualFriends = new ArrayList<>();
            for(int i=0;i<friendList1.size();i++)
            {
                String name1 = friendList1.get(i);
                for(int j=0;j<friendList2.size();j++)
                {
                    String name2=friendList2.get(j);
                    if(name1.equalsIgnoreCase(name2))
                        mutualFriends.add(name1);
                }

            }
            return  mutualFriends;
        }

        public static ArrayList<String>getMutualFriendsV2(ArrayList<String>friendList1,
        ArrayList<String>friendList2)
        {
            ArrayList<String>mutualFriends = new ArrayList<>();
            for(String name1:friendList1)
            {
                for(String name2:friendList2)
                {
                    if(name1.equalsIgnoreCase(name2))
                        mutualFriends.add(name1);
                }

            }
            return  mutualFriends;
        }


        public static ArrayList<String>getMutualFriendsFast(ArrayList<String>friendList1,
        ArrayList<String>friendList2)
        {
            ArrayList<String>mutualFriends = new ArrayList<>();
            HashSet<String>list1set= new HashSet<String>();
            for(String name1:friendList1)
            {
                list1set.add(name1.toLowerCase());

            }
            for(String name2:friendList2)
            {
                if(list1set.contains(name2.toLowerCase()))
                    mutualFriends.add(name2);
            }
            return  mutualFriends;
        }


        public static ArrayList<String>getMutualFriendsFastV2(ArrayList<String>friendList1,
        ArrayList<String>friendList2)
        {
            ArrayList<String>mutualFriends = new ArrayList<>();
            HashMap< String,Integer>list1Map= new HashMap<String,Integer>();
            for(String name1:friendList1)
            {
                list1Map.put(name1.toLowerCase(),1);

            }
            for(String name2:friendList2)
            {
                if(list1Map.containsKey(name2.toLowerCase()))
                    mutualFriends.add(name2);
            }
            return  mutualFriends;
        }



}
