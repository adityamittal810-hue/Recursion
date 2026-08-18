public class SubSet {
    static void subset(String str, int idx, String pro){
    if(idx==str.length())
    {
        System.out.println(pro);
        return;
    }
    char ch = str.charAt(idx);
    subset(str,idx+1,pro+ch);
    subset(str,idx+1,pro);

}
    public static void main(String[] args) {
        String str = "abcd";
        subset(str,0," ");
    }
    
}
