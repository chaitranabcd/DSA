package LOOPS;

import java.util.Scanner;

public class NcrPcr
{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int r = in.nextInt();
        int x = factorial(n);
        int y = factorial(r);
        int z = factorial(n-r);
        System.out.println( x / (y*z));
    }
    public static int factorial(int n)
    {
        int count = 0;
      if(n == 1 || n==0)
          return 1;
      return n*factorial(n-1);

    }
}
