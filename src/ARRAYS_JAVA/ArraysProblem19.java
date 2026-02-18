package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem19
{
    static void main() {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n;i++)
        {
            arr[i] = in.nextInt();;
        }



        for(int i  = 0 ; i < n ; i++)
        {
            if((arr[i]) + (arr[i] +1) == arr[i])
            {

            }
        }
    }
}
