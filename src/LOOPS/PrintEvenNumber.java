package LOOPS;

import java.util.Scanner;

public class PrintEvenNumber
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 2 ; i <= n ; i+=2)
        {
            System.out.print(i+ " ");
        }
    }
}
