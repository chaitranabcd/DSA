package LOOPS;

import java.util.Map;
import java.util.Scanner;

public class CompositeNumber
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int max = 0;
        boolean flag = false ;
        int count = 0;
        for(int i = 2; i <= n-1 ; i++)
        {
            if(n%i==0) //
            {
                System.out.println("this ia a composite number ");
                break;
            }
            count++;
        }
        System.out.println(count);

    }
}
