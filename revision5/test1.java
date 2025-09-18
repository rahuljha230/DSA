package revision5;

public class test1
{
    void fun(int a , int b)
    {
        a =100 ;
        b =200;
//        System.out.println("a ="+a);
//        System.out.println("b ="+b);
    }
    public static void main(String[] args)
    {
      int a =5 , b = 10 ;
      test1 obj =  new test1();
      obj.fun(a,b);
        System.out.println("a ="+a);
        System.out.println("b ="+b);

    }
}

