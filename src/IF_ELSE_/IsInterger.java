package IF_ELSE_;

import java.util.Scanner;

public class IsInterger
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double n = in.nextDouble();
        int x = (int)n;
        System.out.println(x);
        if(n-x == 0)
        {
            System.out.println("is interger");
        }
        else
        {
            System.out.println("is not interger");
        }
    }
}
