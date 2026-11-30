import java.util.*;

public class sample {

    public static int getin(int[] arr)
    {
        int x=0;
        HashSet<Integer> h1=new HashSet<>();

         for (int i=0;i<arr.length;i++)
        {
            if(h1.contains(arr[i]))
            {
                x=arr[i];
                break;
            }
            h1.add(arr[i]);
            
        }
        return x;

       
    }
    public static void main(String args[])
    {
        int[] a={1,2,5,3,5,2,5};

        int g= getin(a);
        System.out.print(g);
    }
    
}
