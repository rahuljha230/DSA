package recursion;
//  when fnt call itself
public class r1
 {
     void fun()
     {
         System.out.println("hello");
         fun();
     }
    public static void main(String[] args)
    {
        r1 obj = new r1();
        obj.fun();

    }
 }




