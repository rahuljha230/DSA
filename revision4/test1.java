package revision4;

class timer
{
     private int hr , min ;
    void fun(int hr , int min)
    {
      this.hr = hr ;
      this.min = min;
    }
    void show()
    {
        System.out.println(hr + " : "+min);
    }
    void sum()
    {
        System.out.println(hr);
    }
}
public class test1
{
    public static void main(String[] args)
    {
       timer t1 = new timer();
       timer t2 = new timer();
       t1.fun(4,50);
       t2.fun(5,45);
       t1.show();
       t2.show();
       t1.sum();
       t2.sum();
    }
}




