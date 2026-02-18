package ARRAYS_JAVA;

public class secondmax {
    public static void main(String[] args)
    {
        int [] arr = {1,3,9,22,44,55,22,67};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length ; i++)
        {
            if(arr[i]>max)
            {
                smax = max;
                max = arr[i];
            }
            else if(arr[i] > smax && arr[i] != max)
            {
                smax = arr[i];
            }
        }
        
        System.out.println(smax);
    }
}
