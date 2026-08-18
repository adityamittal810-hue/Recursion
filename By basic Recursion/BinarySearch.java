public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,6,9,16,36,89,90,93,95};
        int target =36;
        System.out.println("your target element "+ target+" is present on "+search(arr,target,0,arr.length-1)+" index");
    }

        static int search(int [] a ,int target,int s, int e)
        {
            if(s>e)
            {
                return -1;
            }
            
            int m = s +(e-s)/2;
            if(a[m]==target)
            {
                return m;
            }

            if(target<a[m])
            {
                return search(a,target,s,m-1);
            }
            return search(a,target,m+1,e);
        }
}
