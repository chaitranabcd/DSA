package ARRAYS_JAVA;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysProblem13MissinginArray
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = in.nextInt();
        }

        int res = Missing(arr);

        System.out.println(res);
    }
    public static int Missing(int [] arr)
    {
        Arrays.sort(arr);
        int i = 0;
        for( i = 0 ; i < arr.length-1 ; i++)
        {
            if(arr[i] + 1 != arr[i+1])
            {
                return arr[i] + 1;
            }
        }
        return -1;
    }
}
