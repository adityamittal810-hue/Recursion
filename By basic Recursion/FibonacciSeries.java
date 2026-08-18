import java.util.Scanner;
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the index at which you want to print Fibonacci series:-");
        int n = sc.nextInt();
        System.out.println("Your solution:-");
        for(int i=0;i<n;i++)
        {
            System.out.print(fibo(i)+" ");
        }
    }
    static int fibo(int n)// but this code has limitations of large number  above tham 40 and 50 
    // it will show the output slow and int exceeds the limit
    {
        if(n<2)
        {
            return n;
        }
        return fibo(n-1)+fibo(n-2); 
    }   
}
// public class FibonacciSeries {
//     public static void main(String[] args) {
        // int n = 40;
//         int a = 0, b = 1;

//         for (int i = 0; i < n; i++) {     //but this code will work for large values 
//             System.out.print(a + " ");    // but it is solving only problem of slow output 
//             int c = a + b;               // but integer limit extend prblm will always remain in this     
//             a = b;
            // b = c;
//         }
    // }///////
// }