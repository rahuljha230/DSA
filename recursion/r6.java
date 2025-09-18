package recursion;
// change num into binary num
//  25/2 = 12 + 1
//  12/2 = 6  + 0
//  6/2 =  3  +0
// 3/2  =  (1)  + 1  --> 11001 (binary)

public class r6
{
    int sum=0;
    int fun(int x)
    {
        if(x==0)
        {
            return 0;
        }
        else
        {
            int r = x%2;
            fun(x/2);
            sum=sum*10 + r;
            return sum;
        }
    }
    public static void main(String[] args)
    {
        int num=25;
      r6 obj = new r6();
       int ans=obj.fun(num);
        System.out.println("reverse is : "+ans);
    }
}
