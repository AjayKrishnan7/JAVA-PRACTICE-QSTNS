import java .util.*;

public class HashSetH1 {

    public static void getin(int[] arr, int t)
    {
        HashSet<Integer> h1= new HashSet<>();
        int[] x= new int[100];

        for(int i=0;i<arr.length;i++)
        {
            h1.add(arr[i]);
        }

        int k=0;

        for(int h:h1)
        {
            x[k]=h;
            k++;
        }
        System.out.println(h1);

        for(int j=0; j<h1.size()-1;j++)
        {
            for(int z=j+1;z<h1.size();z++)
            {
                if(x[j]+x[z]==t)
                {
                    System.out.println("("+x[j]+","+x[z]+")");
                }
        }
        }

    }

    public static void main(String args[])
    {
       int[] a={1,5,7,-1,5,3,11,-2,-3,13,9,8};
       int target = 10;
       getin(a,target);
       
    }
    
}
