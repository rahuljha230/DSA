package revision;

public class test2
{
    public static void main(String[] args)
    {
        int arr[] = {5,3,9,11,7};
        //           0 1 2  3 4
        int max =arr[0];
        int min =arr[0];
        int i ;
        for(i=1;i<arr.length;i++)
        {
            if (max < arr[i])
            {
                max = arr[i];
            }
            if(min > arr[i])
            {
                min =arr[i];
            }
        }
        System.out.println("maximum : " +max);
        System.out.println("minimum : " +min);
    }
}
