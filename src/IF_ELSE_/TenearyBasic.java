package IF_ELSE_;

import java.util.Scanner;

public class TenearyBasic
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String x = n%2==0 ? "even" : "odd";
        System.out.println(n+ " " + x);
    }
}
