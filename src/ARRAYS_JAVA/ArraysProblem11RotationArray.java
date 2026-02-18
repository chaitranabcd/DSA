package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem11RotationArray
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ;i++)
        {
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();
        k = k%n;

        for( int r = k ; r < n ; r++)
        {
            System.out.print(arr[r] + " ");
        }

        for(int i = 0 ; i < k ; i++)
        {
            System.out.print(arr[i]  +" ");
        }
        System.out.println();

    }
}
