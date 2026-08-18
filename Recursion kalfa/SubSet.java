import java.util.ArrayList;
import java.util.List;
public class SubSet {
    public static void main(String[] args) {
        int[] arr = {4,5,6};// defining array
        List<List<Integer>> ans = subNet(arr); //calling and taking from subnet , the resultant 
                                     //arraylist in this list of list of numbers  as ans
        for(List<Integer> list : ans)
        {// printing that list with for each loop
            System.out.println(list);
        }
    }    
    static List<List<Integer>> subNet(int[] arr){ // passing our array in the subNet function 
                // which is return a list of list of numbers 
        List<List<Integer>> outer = new ArrayList<>(); // creating outer list(list of integer) which 
        // is our main list thta will store all subsets which we return at last

        outer.add(new ArrayList<>());// Here we are adding an empty list as the first subset
           // as every list having a empty subset at the first so we start with it.
        for(int num: arr)
        {
            int n = outer.size();// taking size of current list for copying
            for(int i=0;i<n;i++)
            {
                List<Integer> internal = new ArrayList<>(outer.get(i));
        //making internal as a copy of original list in whic we add a new integer to avery list
                internal.add(num);// adding new number in the internal(copy list)
                outer.add(internal);// after adding add internal to original list of list of integer
            }
        }
        return outer;
    }
}
