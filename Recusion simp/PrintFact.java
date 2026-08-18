import java.util.Scanner;
 public class PrintFact {
    static int fact(int n )
    {
        if(n==1)
        {
            return n;
        }
        return n*fact(n-1);
    }
    public static void main(StringR[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number of which you want factorial:-");
        int n=sc.nextInt();
        System.out.println("The fcatorial of "+n+" is "+ fact(n));
    }
}
