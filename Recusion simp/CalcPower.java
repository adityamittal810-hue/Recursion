import java.util.Scanner;
public class CalcPower {
    static int power(int x,int n)
    {
        if(x==0)
        {
            return 0;
        }
        if(n==0)
        {
            return 1;
        }
        return x*power(x,n-1);
        
    }
    public static void main(StringR[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base number:-");
        int x = sc.nextInt();
        System.out.print("Enter the power of the base:-");
        int n = sc.nextInt();
        int ans = power(x,n);
        System.out.println(ans);
    }
    
}
