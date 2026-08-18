import java.util.Scanner;
public class Stream {
    static void Skip(String p, String up, int count)
    {
        if(up.isEmpty()){
            System.out.println("Your resultant String:-"+ p);
            System.out.println("Your String has " + count +" a's");
            return;
        }

        char ch = up.charAt(0);

        if(ch=='a')
            {
                Skip(p,up.substring(1),count+1);
            }
            else{
                Skip((p+ch), up.substring(1), count);
            }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you String:-");
        String up = sc.next();
        Skip("",up,0);
    }
    
}
