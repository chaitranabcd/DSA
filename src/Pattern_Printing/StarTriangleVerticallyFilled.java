package Pattern_Printing;

import java.util.Scanner;

public class StarTriangleVerticallyFilled
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 1 ; i <= n  ; i++)
        {
            for( int j = 1 ; j <= i-1 ; j++ )
            {
                System.out.print("  ");
            }
            for(int s = 1 ; s <= n-i+1; s++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        /*for(int i = 1 ; i <= n ; i++)
        {
            for( int j = 1 ; j <= n ; j++ )
            {
                if(i+j>n)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }*/
    }
}
