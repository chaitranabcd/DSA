package LOOPS;
import java.util.*;

public class AverageBatting
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        while(true)
        {
            int n = in.nextInt();
            if(n==0)
            {
                break;
            }
            sum +=n;
            count++;
        }
        System.out.println(count );
        System.out.println(sum/count+ " ");

    }
}
