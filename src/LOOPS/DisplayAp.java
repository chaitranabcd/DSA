package LOOPS;

import java.util.Scanner;

public class DisplayAp
{
    public static void main(String[] args)
    {
        Scanner in  = new Scanner(System.in);
        int n = in.nextInt();

        for(int i = 2 ; i <= 3*n-1 ; i+=3)
        {
            System.out.print(i+ " ");
        }
    }
}
