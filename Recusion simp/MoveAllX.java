public class MoveAllX {
    static void MoveX(String str ,int count , int idx, String newS )
    {
        if(idx==str.length()-1)
        {
            for(int i=0;i<count;i++)
            {
                newS+='x';
            }
        System.out.println("Your sorted String:-"+newS);
        System.out.println("There are "+count+" x in your String");
        return;
        }
        char ch = str.charAt(idx);
        if(ch=='x')
        {
            count++;
            MoveX(str,count,idx+1,newS);
        }
        else
        {
            newS+=ch;
            MoveX(str,count,idx+1,newS);
        }


    }
    public static void main(String[] args) {
        String str = "axdxsnxxfiksxx";
        MoveX(str,0,0," ");
    }
    
}
