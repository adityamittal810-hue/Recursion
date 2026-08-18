public class Subseuquence {
    static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
    static void combination(String str, int idx,String up)
    {
        if(idx==str.length()){
            System.out.println(up);
        return;
        }
        char ch = str.charAt(idx);

    }
    public static void main(String[] args) {
        String str = "23";
        combination(str,0,"");
    }
}
