package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem5findarrayelement
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = in.nextInt();
        }
        Find(arr,k);
        System.out.println(Find(arr,k));
    }
    public static int  Find(int [] arr, int k)
    {
        int i;
        for(i = 0 ; i < arr.length ; i ++)
        {
            if(arr[i] == k)
            {
                return i;
            }
        }
        return i;
    }
}
