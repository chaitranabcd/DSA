package IF_ELSE_;

import java.util.Scanner;

public class Division
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter a number : ");
        int n = in.nextInt();

        if(n%3==0 && n%5 ==0 )
        {
            System.out.println("divisible by  3 and 5");
        }
        else if( n %5 == 0)
        {
            System.out.println("divisle by 5");
        }
        else if ( n%3==0)
        {
            System.out.println("divisible by 3");
        }
        else
        {
            System.out.println("not divisible by 3 and 5");
        }
    }
}
