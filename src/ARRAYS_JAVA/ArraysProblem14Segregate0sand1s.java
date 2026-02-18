package ARRAYS_JAVA;

public class ArraysProblem14Segregate0sand1s
{
    public static void main(String[] args) {
        // usinf two pointer approch i will do;


        int [] arr = {1,0,1,0,1,0,0};
        int i = 0;
        int j = arr.length - 1;
        while(i<j)
        {
            if(arr[i] == 0)
            {
                i++;
            }
            if(arr[j] == 1)
                j--;
            else if(arr[i] == 1 && arr[j] == 0)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                ++i;
                --j;
            }

        }
        for(int k = 0 ; k < arr.length ; k++)
        {
            System.out.print(arr[k] + " ");
        }
    }
}
