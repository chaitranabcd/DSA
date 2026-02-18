package ARRAYS_JAVA;
import java.util.*;
public class ArraysBasic
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
    //        int [] arr = {4,5,6,5,1,23,1,2,3,2,};
//        int i = 0;
//        do{
//            System.out.print(arr[i] + " ");
//            i++;
//        }while(i < arr.length);
        int n = in.nextInt();
        int [] arr = new int[n];
        int left = 0,right = 0;
        for(int i = 0 ; i < n ; i ++)
        {
            arr[i] = in.nextInt();
        }
        for(int i = 1 ; i < n ; i ++)
        {
            left += arr[i];
        }
        for(int i = n-2 ; i >= 1 ; i --)
        {
            right += arr[i];
        }
        System.out.println(left + " " + Math.abs(left - right) + " " + right);


    }
}
