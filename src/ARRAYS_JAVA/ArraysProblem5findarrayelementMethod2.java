package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem5findarrayelementMethod2
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int [] arr = {1,2,3,6,5,4,8,9,845,2,2};
        int target = 2;
        int found = -1;
        for(int i = arr.length-1; i > 0 ; i--)
        {
            if(arr[i] == target)
            {
                found = i;
                break;
            }
        }
        if(found != -1) System.out.println("array indexes postion is " + found);
        else System.out.println("not found");


    }
}
