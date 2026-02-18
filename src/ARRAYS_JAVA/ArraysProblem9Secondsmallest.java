package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem9Secondsmallest
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int [] arr = {10,5,2,3,1,3,2,1,4,2};
        int n = arr.length;
        int min1 = Integer.MAX_VALUE;
        for(int i = 0 ; i<n ; i++)
        {
            if(arr[i] < min1)
            {
                min1 = arr[i];
            }
        }
        int min2 = Integer.MAX_VALUE;
        System.out.println(min2);  for(int i = 0 ; i < n ; i++)
        {
            if(arr[i] < min2 && arr[i] != min1 )
            {
                min2 = arr[i];
            }
        }
        System.out.println(min2 +" ");
    }
}
