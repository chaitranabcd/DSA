package Pattern_Printing;

import java.util.Scanner;

public class SpecialPrinting
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 1 ; i <= n ; i++)
        {
            for(int j = 1 ; j <=n  ; j++)
            {
                int x = i>j ? j : i;
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
