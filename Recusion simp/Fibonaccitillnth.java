import java.util.Scanner;
public class Fibonaccitillnth {
    static void fibo(int a,int b,int n)
    {
        if(n<0)
        {
            System.out.println(-1);
        }
        System.out.print(a+" ");
        if(n==1)
        {
            return;
        }
        if(n>1)
        {
        int c=a+b;
        a=b;
        b=c;
        fibo(a,b,n-1);
        }
    }
    public static void main(StringR[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the index till which you have to print fibopnacci series:-");
        int n = sc.nextInt();
        int a=0;
        int b=1;
        System.out.print("Your Fibonacci series of till "+n+"th index :- ");
        fibo(a,b,n);
    }
}
