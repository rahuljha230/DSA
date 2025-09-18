package revision;
// odd - even
public class test6
{
    public static void main(String[] args)
    {
        int[] arr ={1,2,3,4,5,6,7,8,9};
        int odd[] = new int[arr.length];
        int even[]= new int[arr.length];
        int i, e=0,o=0;
        for(i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                even[e] = arr[i];
                e++;
            }
        else
            {
                odd[o]=arr[i];
                o++;
            }
        }
        System.out.println("even no : " );
        for(i=0;i<e;i++)
        {
            System.out.println(even[i] +" ");
        }

        System.out.println("odd no : ");
        for(i=0;i<o;i++)
        {
            System.out.println(odd[i]+ " ");
        }

    }
}
