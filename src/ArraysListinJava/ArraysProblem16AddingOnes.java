package ArraysListinJava;

import javax.management.ValueExp;
import java.util.Collection;
import java.util.Collections;
import java.util.Vector;

public class ArraysProblem16AddingOnes
{   
    public static void  main(String[] args)
    {
        int [] arr = {9,9,9};
        ArraysProblem16AddingOnes obj = new ArraysProblem16AddingOnes();
        Vector<Integer> r = obj.addOne(arr);
        System.out.println(r);

    }
    Vector<Integer> addOne(int [] arr)
    {
        Vector<Integer> v = new Vector<>();
        int carry = 1;

        for(int i = arr.length - 1 ; i >= 0 ; i--)
        {
            if(arr[i] < 9)
            {
               v.add(arr[i]++);
               return v;
            }
            v.add(arr[i],0);
        }
        return v;
    }
}

/* for(int i = arr.length - 1 ; i >=0 ; i--)
        {
            if(arr[i] + carry <= 9) // if 8 + 1 = 9 so output is add same as arr[i] element and
            {                       // so make the carry bit to zero ;
                v.add(arr[i] + carry );// 998  (arr[i])
                carry = 0;           //   001  (carry bit ) last digit of added after is is also below 9 and make 1 bit  of carry
                                                                           //
            else
            {
                v.add(0);
                carry = 1;
            }
        }*/
