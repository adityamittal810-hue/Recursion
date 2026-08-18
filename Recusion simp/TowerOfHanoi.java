public class TowerOfHanoi
{
    static void towerhanoi(int n, String src,String hel,String dst)
    {
        if(n==1)
        {
            System.out.println("Move disk " + n + " from " + src + " to "+dst);
            return;
        }
        towerhanoi(n-1,src,dst,hel);
        System.out.println("Move disk " + n + " from "+src+" to "+dst);
        towerhanoi((n-1), hel, src, dst);
    }
    public static void main(String[] args) {
        int n =3;
        towerhanoi(n,"S","H","D");
    }
}
