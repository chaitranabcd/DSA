package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem10Reversearray
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int [] arr = {3,19,56,9,83,18,24,85,14};
        /*int count = 0;
        int i = 0, j = arr.length-1;
        while(i<j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
            count++;
        }
        for (int el : arr)
        {
            System.out.print(el + " ");
        }
        System.out.println();
        System.out.println(count);*/
        // some part is change ina arrays i = 2 or i = 5 element swap;
        int i = 2, j = 5;
        while(i<j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int el : arr)
        {
            System.out.print(el + " ");
        }
    }
}
