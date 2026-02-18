package LOOPS;

import java.util.Scanner;

public class NumberReverse
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0;
        while(n!=0)
        {
           int r = n%10;
           sum = sum * 10 + r;
           n = n / 10;
        }
        System.out.println(sum);
    }
}
