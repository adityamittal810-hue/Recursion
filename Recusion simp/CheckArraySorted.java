import java.util.Scanner; 
public class CheckArraySorted {
    static boolean IsSorted(int[] a,int idx)
    {
        if(idx==a.length-1)
        {
            return true;
        }
        if(a[idx]<a[idx+1])
        {
            return IsSorted(a,idx+1);
        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of your array:-");
        int n = sc.nextInt();
        System.out.println("Enter the Elemenst of yor array:-");
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println(IsSorted(arr,0));
    }
}
