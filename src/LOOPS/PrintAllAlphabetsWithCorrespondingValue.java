package LOOPS;

import java.util.Scanner;

public class PrintAllAlphabetsWithCorrespondingValue
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        for(int i = 1 ; i <= 128 ; i++)
        {
            System.out.println((char)i + " " + i);
        }
        System.out.println();
    }
}
