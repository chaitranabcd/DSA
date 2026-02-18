package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem8SecondLargest
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i<n ; i++)
        {
            arr[i] = in.nextInt();
        }
        int max  = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
        int max1 = Integer.MIN_VALUE;
        for(int i = 0 ; i <n ; i++) {
            if(arr[i] > max1 && arr[i] != max)
            {
                max1 = arr[i];
            }
        }
        System.out.println(max1);

    }
}
