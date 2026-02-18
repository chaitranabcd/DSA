package LOOPS;

import java.util.Scanner;

public class GpDisplay
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = 1 , r = 2;
        int count1 = 0 , count2 = 0;
        for(int i = 1 ; i <= Math.pow(2,n-1) ; i*=2)
        {
            System.out.print(i + " ");
            count1++;
        }
        System.out.println();
        System.out.println(count1++);
        for(int i = 1 ; i <= n ;i++)
        {
            System.out.print(a + " ");
            a *=r;
            count2++;
        }
        System.out.println();
        System.out.println(count2++);

    }
}
