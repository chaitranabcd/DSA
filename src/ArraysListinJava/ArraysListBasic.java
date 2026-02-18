package ArraysListinJava;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class ArraysListBasic
{
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        // arr.add(10);
        // arr.add(20);
        // arr.add(30);
        // arr.add(40);
        // arr.add(50);
        // arr.add(60);
        // System.out.println(arr.get(3));
        // arr.set(3,90);
        // System.out.println(arr);
        // input from the user;
        Scanner in = new Scanner(System.in);
        int n = arr.size();
        for(int i = 0 ; i < n ; i++)
        {
            int x = in.nextInt();
            arr.get(x);
        }
        System.out.println(arr);
        

    }
}
