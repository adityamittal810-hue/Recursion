import java.util.Scanner;
public class SubSquence {
    static int count =0;
    static void subSeq(String p,String up)
    {
        if(up.isEmpty())
        {
            System.out.println(p);
            count++;
        return;
        }
         char ch = up.charAt(0);
         // here we are applyimng two approaches either we are taking that element or 
         // not taking that element in our subsets/subseq
          subSeq(p,up.substring(1));// Not taking thta element
          subSeq(p+ch,up.substring(1));
          // taking that elements in our subsequece 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String:-");
        String up = sc.next();
        subSeq(" ",up);
        System.out.println("There are "+count+" subsequence in your string.");
    }
    
}
