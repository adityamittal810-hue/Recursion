import java.util.ArrayList;
public class PermutationsArraylist {

        static ArrayList<String> permutationsList(String p, String up)
        { // static function permutations list array list of string type 
            if(up.isEmpty())
            {// when  unprocessed become empty
                ArrayList<String> list = new ArrayList<>();//initialising list(Arraylist of string )
                list.add(p);  // adding all the processed string in a list
                return list; // returning list to the mani programme 
            }
            char ch = up.charAt(0);// taking first letter of unprocessed string 

            ArrayList<String> ans =  new ArrayList<>();// creating ans(arraylsit fo string type) in which 
            // we will add our all the subsets string
            for(int i=0;i<=p.length();i++)
            {// running for loop for how many calls we want for different making subsets hi
                String f = p.substring(0,i);// taking in f first substring in a certain call 
                String s = p.substring(i,p.length());// taking in s second substring next adjacent substring

                ans.addAll(permutationsList(f+ch+s,up.substring(1)));// calling premu func and 
                // passing f+ch+s as processed string(in this all combinations of substring (come one by one) 
                // are available which will come when calls are made for every new combinations )
            }
            return ans;
        }
    public static void main(String[] args) {  // main function
        ArrayList <String> ans = permutationsList("","abc"); // intialising arraylist of string type(ans)
        // and callling permuatations functions and apssinf en empty string and our main string
        System.out.println(ans);// printing the ans
    }
    
}
