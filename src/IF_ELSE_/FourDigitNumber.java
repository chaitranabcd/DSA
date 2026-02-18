package IF_ELSE_;

import java.util.Scanner;

public class FourDigitNumber
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if(n>999 && n <= 9999)
        {
            System.out.println("it is a four digit number");
        }
        else
        {
            System.out.println("not a four digit number ");
        }

    }
}
