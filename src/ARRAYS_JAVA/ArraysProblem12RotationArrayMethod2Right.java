package ARRAYS_JAVA;

import java.util.Scanner;

public class ArraysProblem12RotationArrayMethod2Right
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] nums = new int[n];
        int k = in.nextInt();
        for(int i = 0 ; i<n ;i++)
        {
            nums[i] = in.nextInt();
        }
        rotate(nums , k);
    }
    public static void rotate(int[] nums, int k)
    {
        int i = 0 ;
        int j = nums.length -1;
        while(i<j)
        {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        i = 0 ; j = k;
        while(i<j)
        {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        i = k+1 ; j = nums.length-1;
        while(i<j)
        {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }

        for(int el : nums)
        {
            System.out.print(el + " ");
        }

    }
}
