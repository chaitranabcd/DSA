package Pattern_Printing;

import java.util.Scanner;

public class PrintLowerUpperCaseAlphabet
{
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);

        int n = in.nextInt();



        for(int i = 1; i <= n ; i++)
        {
            for(int j = 1; j <= n ; j++)
            {
                if(i%2==1)
                {
                    System.out.print((char)(i+64) + " ");
                }
                else
                {
                    System.out.print((char)(i+96) + " ");
                }
            }
            System.out.println();
        }
    }
}
