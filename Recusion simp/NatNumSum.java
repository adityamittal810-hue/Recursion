
import java.util.Scanner; 
public class NatNumSum
{
    static void printN(int i,int n,int sum)
    {
        if(n<0)
        {
            System.out.println(-1);
            return;
        }
        if(i==n)
        {
            sum=sum+i;
            System.out.println(sum);
            return;
        }
        sum=sum+i;
        printN(i+1,n,sum);

    }
    public static void main(StringR[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number that you want the natural sum till that number:-");
        int n = sc.nextInt();
        printN(1,n,0);
    }
}
