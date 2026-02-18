package IF_ELSE_;

import java.util.Scanner;

public class TernearyinVariable
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int x = a>b? ( a > c ? a : c) : ( b > c ? b : c);
        System.out.println(x);
    }
}
