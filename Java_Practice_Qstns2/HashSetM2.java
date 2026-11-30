import java .util.*;

public class HashSetM2
{
    public static int getin(int[] arr)
    {
        int c=1;
        int m=0;
        
        int[] a=new int[1000];
        HashSet<Integer> h1= new HashSet<>();
    

        for(int i=0;i<arr.length;i++)
        {
            h1.add(arr[i]);
        }
        
        System.out.println(h1);
        int p=0;
        //convert hash back to array (a)
        for(int k: h1)      // Looping Hash
            {
                a[p]=k;
                p++;

            } 
            Arrays.sort(a);

        for(int j=0;j<a.length-1;j++)
        {
            if(a[j]+1==a[j+1])
            {
                c=c+1;
            }
            else
            {
                if(c>m)
                {
                    m=c;
                    c=1;
                }
            }
        }
        return m;
    }
    public static void main(String args[])
    {
        int[] arr2={100,200,1,3,2,1,5,6,1,7,8,9,6};
        int g=getin(arr2);
        System.out.print(g);
    }
}