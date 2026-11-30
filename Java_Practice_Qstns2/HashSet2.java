import java.util.HashSet;
import java.util.*;

public class HashSet2
{
    public static HashSet<Integer> getin(int[] arr1, int[] arr2)
    {
        int x=0;
        int y=0;
        int z=0;

        HashSet<Integer> hash1= new HashSet<>();
        HashSet<Integer> hash2= new HashSet<>();
        HashSet<Integer> hash3= new HashSet<>();

        for(int i=0; i<arr1.length; i++)
        {
            hash1.add(arr1[i]);
        }

        for(int j=0; j<arr2.length; j++)
        {
            hash2.add(arr2[j]);
        }

        hash1.removeAll(hash2);

        x=Collections.min(hash1);
        y=Collections.max(hash1);
        z=x+y;
        
        hash3.add(x);
        hash3.add(y);
        hash3.add(z);

        return hash3;

    }
    public static void main(String[] args)
    {
        int[] arr1={1,2,1,3,2,1};
        int[] arr2={3,2,2,4,5,3};
        HashSet<Integer> h = new HashSet<>();
        h=getin(arr1,arr2);
        System.out.print(h);
        
    }
}