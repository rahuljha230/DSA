package recursion;
// reverse no using recursion
public class r5
{
    int sum=0;
    int fun(int num)
    {
        if(num ==0)
        {
            return 0 ;
        }
        else
        {
            int r = num%10;
            sum= sum*10 + r;
           // System.out.print( r);
            fun(num/10);
            return sum ;
        }
    }

    public static void main(String[] args)
    {
        int num = 1234;
        r5 obj = new r5();
        int ans = obj.fun(num) ;
        System.out.println("reverse : " + ans);

    }
}
