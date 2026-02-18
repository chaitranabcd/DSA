package LOOPS;

import java.util.Scanner;

public class aRaiseb
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int p = 1;
        for(int i = 1; i<= b ; i++)
        {
            p *= a;
        }
        System.out.println(p);
    }
}
