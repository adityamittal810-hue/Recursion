
import java.util.Scanner;
public class StringReverse {
    static void printRev(StringR str, int idx)
    {
        if(idx==0)
        {
            System.out.println(str.charAt(0));
            return;
        }
        System.out.print(str.charAt(idx));
        printRev(str,idx-1);
    }
public static void main(StringR[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your String:- ");
    StringR str = sc.nextLine();
    printRev(str,str.length()-1);
}
}
