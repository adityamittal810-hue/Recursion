public class FibonacciIndexPrint {
    public static void main(String[] args) {
        System.out.println(fibo(4));
    }

    static int fibo(int n) {
        if (n < 2) {
            return n;
        }

        return fibo(n - 1) + fibo(n - 2);// this code only returning the number which is present on that 
        //index in the fibonacci series 
        // meann if you pass 4 so it will print the that  number which is present on nth index in 
        // Fibonacci series 
    }
}