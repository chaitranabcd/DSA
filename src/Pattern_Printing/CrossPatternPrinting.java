package Pattern_Printing;

import java.util.Scanner;

public class CrossPatternPrinting
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int m = in.nextInt();
        int n = in.nextInt();
        for(int i = 1 ; i <= m; i++)
        {
            for(int j = 1 ; j <= n ; j++)
            {
                if( i == j || j == n-i+1 )
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
