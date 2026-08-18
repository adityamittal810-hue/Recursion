import java.util.HashSet;
public class Subsethashset {
    static void removedupli(String  str, int idx, String newstring,HashSet<String> set)
    {
        if(idx==str.length())
        {
            if(set.contains(newstring))
            {
                return;
            }else{
                System.out.println(newstring);
                set.add(newstring);
                return;
            }
        }
        char ch = str.charAt(idx);
        removedupli(str,idx+1,newstring,set);
        removedupli(str,idx+1,newstring+ch,set);
    }
    public static void main(String[] args) {
        HashSet <String> set = new HashSet<>();
        String str = "aaa";
        removedupli(str,0,"",set);
        
    }
}
