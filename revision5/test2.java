package revision5;

public class test2
{
    void fun(int arr[])
    {
        arr[0]=99;
    }
    public static void main(String[] args)
    {
        int []arr ={11,22,33};
        test2 obj = new test2();
        obj.fun(arr);
        System.out.println(arr[0]);

    }
}
