package Pattern_Printing;

import java.util.Scanner;

public class PyramidMethod2
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int nsp = n-1 ;
        int nst = 1;
        for(int i = 1 ; i <= n  ; i++)
        {
            for( int j = 1 ; j <= nsp ; j++ )
            {
                System.out.print("  ");
            }
            for(int s = 1 ; s <= nst ; s++)
            {
                System.out.print("* ");
            }
            nsp--;
            nst += 2;
            System.out.println();
        }

        nsp = 1;
        nst = 2*n-3;
        for(int i = 1 ; i <= n  ; i++)
        {
            for( int j = 1 ; j <= nsp ; j++ )
            {
                System.out.print("  ");
            }
            for(int s = 1 ; s <= nst ; s++)
            {
                System.out.print("* ");
            }
            nsp++;
            nst -= 2;
            System.out.println();
        }

    }
}
