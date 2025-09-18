package revision;

import java.lang.reflect.Array;
import java.util.Scanner;

public class test3
{
    public static void main(String[] args)
    {
        Scanner sc =  new Scanner(System.in);
        int arr[]={5,3,9,11,7};
        //         0 1 2  3 4
        System.out.println("Enter item : ");
        int item = sc.nextInt();
        int i , c=0;
        for(i=0;i<arr.length;i++)
        {
            if(item == arr[i])
            {
                c++;
                System.out.println("Item found at location : "+i );
                break;
            }
        }
        if(c==0)
        {
            System.out.println("Not found");
        }

    }
}
