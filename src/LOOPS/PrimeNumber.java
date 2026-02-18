package LOOPS;

import java.util.Scanner;

public class PrimeNumber
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        long  n = in.nextLong();
        int count = 0;
        boolean flag = true; // at starting i am assuming it is a prime number;
        for(int i = 2 ; i <= n/i ; i++)
        {
            if(n%i == 0)
            {
                flag = false;
            }
            count++;
        }
        if(n==1) System.out.println("Neither prime nor composite number");
        else if(flag == false) System.out.println("not a prime number ");
        else System.out.println("prime");


        System.out.println(count);



        // super
    }
}
