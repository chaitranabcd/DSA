package LOOPS;

import java.util.Scanner;

public class Homework
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int a = 99,d=-4;
        for(int i = 1 ; i <= n ; i++)
        {
            System.out.print(a+ " ");
            a +=d;
        }
    }
}
