public class RemoveDupli {
    public static boolean[] map = new boolean[26];

    static void remove(String str , int idx, String p)
    {
        if(idx==str.length())
        {
            System.out.println(p);
            return;
        }
        char ch = str.charAt(idx);
        if(map[ch-'a']== true)
        {
            remove(str,idx+1,p);
        }
        else
        {
            map[ch-'a'] = true;
            p+=ch;
            remove(str,idx+1,p);
        }
    }
    public static void main(String[] args) {
        String str = "abbccda";
        remove(str,0,"");
    }
}
