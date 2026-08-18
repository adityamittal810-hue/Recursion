public class Permutations {
    static void permutations(String p, String up)
    {
        if(up.isEmpty())
        {// here we are printing our resultant string(processed)after processing thw whole string 
            System.out.println(p);// as(unprocessesed)
            return;
        }

        char ch = up.charAt(0);// here we are taking first index of unprocessesed string
        // for playing with the first letter in which we place other elements before and after of that first letter 
        for(int i=0;i<=p.length();i++)
        { // runnign loop for how many calls we required to make subsets
            String f = p.substring(0,i);// taking subtring as f from 0 index to first for first call
            String s = p.substring(i,p.length());// taking substring from ith index to current processed string
            permutations(f+ch+s,up.substring(1));// caling permuatations function 
            // and passing newly create substring for subset in processed string and passing reamaing
            // string as unprocessed of which elements we didn't use yet
        }
    }
    public static void main(String[] args) {
        permutations("","abc");// Here we are passing the input our"abc string
    }
}
