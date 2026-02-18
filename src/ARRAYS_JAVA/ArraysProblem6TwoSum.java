package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem6TwoSum
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ; i++)
        {
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();
        int [] res = twoSum(arr,k);
        if(res.length == 0)
        {
            System.out.println("no pair found");
        }
        else {

            System.out.println(res[arr[0]]+ " " + res[arr[1]]);
        }

    }
    public static int[] twoSum(int[] arr, int k)
    {
        for(int i = 0 ; i < arr.length ; i++)
        {
            for(int j = i + 1 ; j < arr.length ; j++)
            {
                if(arr[i] + arr[j] == k)
                    return new int[] {i,j};
            }
        }
        return new int[]{};
    }

}
