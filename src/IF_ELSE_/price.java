package IF_ELSE_;

import java.util.Scanner;

public class price
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter cost prize : ");
        double  n = in.nextDouble();
        System.out.print("enter selling  prize : ");
        double  m  = in.nextDouble();

        if(m>n)
        {
            System.out.print("profit only " + (m-n)/n * 100 );
        }
        else  if (m<n)
        {
            System.out.println("loss only " + (n-m)/m * 100);
        }
        else
        {
            System.out.println("no loss or no profit");
        }
    }
}
