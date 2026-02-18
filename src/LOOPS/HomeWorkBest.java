package LOOPS;
import java.util.*;
public class HomeWorkBest
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a1 = 1, d1 = n-3;
        int a2 = n, d2 = n-4;
        for(int i = 1 ; i <= n ; i++)
        {
            System.out.print(i + " ");
            for(int j = n ; j >= 1 ; j--)
            {
                System.out.print(a2 + " ");
                a2 -= 1;
                break;
            }
            a1 -= 1;
        }
    }
}
