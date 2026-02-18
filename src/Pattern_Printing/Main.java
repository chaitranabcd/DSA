package Pattern_Printing;

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = in.nextInt();
        }
        for(int i = 0 ; i < n ; i++)
        {
            if(arr[i] == -1) continue;
            for(int j = i+1 ; j < n ; j++)
            {
                if(arr[i]== arr[j])
                {
                    arr[j] = -1;
                }
            }
        }
        for(int j : arr)
        {
            if(j != -1)
                System.out.print(j + " ");
        }
    }
}
