import java.util.HashMap;

public class Anagram 
{
    void main() 
    {
      String str1="yuqtwduwk";
      String str2="jhgfQGJ";  
    }
    boolean isAnagram(String str1,String str2)
    {
        boolean result =true;
        if(str1==null || str2==null)
        {
            return false;
        }
        if(str1.length()!=str2.length())
        {
            return false;
        }
    }

    HashMap<Character,Integer>str1Map =new HashMap<Character,Integer>();
    for(int i=0;i<str1.length();i++)
    {
        Character ch = str1Map.get(ch);
        if(str1Map.containsKey(ch))
        {
          Integer currentCount =str1Map.get(ch);
          currentCount=currentCount+1;
          str1Map.put(ch, currentCount);
        }
        else
        {
        str1Map.put(str1.charAt(i),1);
        }
    }
    for(int i=0;i<str2.length();i++)
    {
        Character ch = str2.charAt(i);

    }
    if(result)
    {
    for(Character ch :str1Map.keySet())
    {
        if(str1Map.get(ch)!=0)
        {
            result =false;
            break;
        }
    }
    }

    return result;
    
}
