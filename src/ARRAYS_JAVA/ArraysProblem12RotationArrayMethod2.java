package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem12RotationArrayMethod2
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int [] arr = {6,8,1,2,4,9,0};
        int k = 3;
        int i =0,j = k-1;
        while(i<j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        i = 3 ; j = arr.length - 1;
        while(i<j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        i = 0; j = arr.length - 1;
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
