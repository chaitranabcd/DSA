package LOOPS;

import java.util.Scanner;

public class ReverseString
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        String res = "";
        int n = str.length();
        for(int i = 0 ; i < n  ; i++)
        {
            if(str.charAt(i) == str.charAt(n-1))
            {
                System.out.println();
            }
        }
    }
}
