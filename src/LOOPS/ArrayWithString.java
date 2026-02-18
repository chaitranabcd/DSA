package LOOPS;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayWithString
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String [] arr = new String[n];
        for(int i  = 0 ; i < n ; i++)
        {
            System.out.println(Arrays.toString(arr));
        }

        
    }
}
