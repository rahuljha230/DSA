package java2025;

public class p1
{
    public static void main(String[] args)
    {
        int[] array = {10, 20, 5, 15, 30, 25};


        int largest = array[0];
        for (int i = 1; i < array.length; i++)
        {
            if (array[i] > largest)
            {
                largest = array[i];
            }
        }
        System.out.println("The largest element in the array is: " + largest);
    }
}



