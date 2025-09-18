package revision;
//11 22 33 44 55
//0  1  2  3  4
//   i
//22 33 44 55 11
public class test4
{
    public static void main(String[] args)
    {
        int arr[]={11,22,33,44,55};
        int t= arr[0],i,j;
        // dragging
        for(i=1;i<arr.length;i++)
        {
           arr[i-1] = arr[i];
        }
        arr[arr.length-1] = t ;
        System.out.println("Elements are : ");
        for(i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] +" ");
        }
    }
}





