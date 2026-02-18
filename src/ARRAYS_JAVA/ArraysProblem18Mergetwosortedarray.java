package ARRAYS_JAVA;

public class ArraysProblem18Mergetwosortedarray
{
    public static void main(String[] args)
    {
        int[] a = {2,5,6,7,8};
        int [] b = {1,3,4,5,7,8};
        int n = a.length;
        int m = b.length;
        int [] c = new int[n+m];

        int i = 0, j = 0;
        int k = 0;
        while((i<n && j < m))
        {
            if(a[i] > b[j])
            {
                c[k] = b[j];
                j++;
            }
            else
            {
                c[k] = a[i];
                i++;
            }
            k++;
        }

        if(i==n)
        {
            while(j < m)
                c[k++] = b[j++];
        }
        else {
            while(i < n)
                c[k++] = a[i++];
        }

        for(int ele : c)
        {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
