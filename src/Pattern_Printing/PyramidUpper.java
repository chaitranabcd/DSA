package Pattern_Printing;

import java.util.Scanner;

public class PyramidUpper
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int count = 0;
        for(int i = 1 ; i <= n  ; i++)
        {
            for( int j = 1 ; j <= n-i ; j++ )
            {
                System.out.print("  ");
                count++;
            }
            for(int s = 1 ; s <= 2*i-1; s++)
            {
                System.out.print(s+ " ");
                count++;
            }
            System.out.println();
        }
        System.out.println(count+ " ");
    }
}
