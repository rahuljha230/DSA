package revision;

public class test5
{
    public static void main(String[] args)
    {
        int[] arr={9,5,6,2,1,4};
        int i;
        for(i=1;i<arr.length;i++)
        {
          int key = arr[i];
           int j = i-1;
           while(j>=0 && key<=arr[j])
           {
              arr[j+1] = arr[j];
               j--;
           }
           arr[j+1] = key ;
        }
        System.out.println("After sorting : ");
        for(i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] +" ");
        }
    }
}

