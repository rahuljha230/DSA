package recursion;

public class r3
{
    int fun(int x)
    {
        if(x<=1)
        {
            return 1;
        }
        else
        {
            int i= x*fun(x-1);
           return i;
        }
    }
    public static void main(String[] args)
    {
     int num=5;
     r3 obj = new r3();
     int ans = obj.fun(num);
        System.out.println("factorial of num : " + ans);
    }
}

