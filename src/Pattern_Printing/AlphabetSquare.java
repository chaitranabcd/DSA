package Pattern_Printing;

import java.util.Scanner;

public class AlphabetSquare
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        /*for(int i = 1; i <= n ; i++)
        {
            int ch = 65;
            for(int j = 1; j <= n ; j++)
            {
                System.out.print((char)ch + " ");
                ch = (char)ch + 1;
            }
            System.out.println();
        }*/
 //       output ; when we declared ch = 65 inside the loop
//        A B C D
//        A B C D
//        A B C D
//        A B C D

        /*int ch = 65;
        for(int i = 1; i <= n ; i++)
        {
            for(int j = 1; j <= n ; j++)
            {
                System.out.print((char)ch + " ");
                ch = (char)ch + 1;
            }
            System.out.println();
        }*/
//        output is :  when ch = 65 declared outside the loop
//        A B C D E
//        F G H I J
//        K L M N O
//        P Q R S T
//        U V W X Y



    }
}
