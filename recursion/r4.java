package recursion;
// power using recursion
public class r4
{
    int fun(int a,int b)
    {
        if (b == 0)
        {
            return 1;
        } else
        {
            return a * fun(a, b - 1);
        }
    }
        public static void main(String[] args)
        {
            int a=2 , b=5 ;
         r4 obj= new r4();
        int ans= obj.fun(a,b);
        System.out.println("power : "+ans);

       }
}
