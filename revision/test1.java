package revision;

import java.util.Scanner;

public class test1
{
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size : ");
        int size = sc.nextInt();
        int arr[]= new int [size];
        System.out.println("Enter the elements : ");
        int i ;
        for(i=0;i<arr.length;i++)
        {
            arr[i] = sc.nextInt();

        }
        System.out.println("elements are : ");
        for (i=0;i<arr.length  ;i++)
            System.out.println(arr[i]);
    }
}


