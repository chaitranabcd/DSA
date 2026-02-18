package LOOPS;

import java.util.Scanner;

public class CodeForce
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while(t-->0)
        {
            boolean flag = false;
            String str = in.nextLine();
            for(char ch : str.toCharArray())
            {
                if(ch == 'Y')
                {
                    flag = true;
                    break;
                }
                else if(ch == 'N')
                {
                    flag = false;
                    break;
                }
            }
            if(flag)
            {
                System.out.println("Yes");
            }
            else
            {
                System.out.println("NO");
            }
        }
    }
}
