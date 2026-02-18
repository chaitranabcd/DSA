package Pattern_Printing;

import java.util.Scanner;

public class SpecialPrinting2
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 1 ; i <= 2*n-1 ; i++)
        {
            for(int j = 1 ; j <=2*n-1  ; j++)
            {
                int a = i ,b = j;
                if(a>n) a = 2*n-i;
                if(b>n) b = 2*j-1;
                System.out.print(Math.min(a,b)+ " ");
            }
            System.out.println();
        }
    }
}
