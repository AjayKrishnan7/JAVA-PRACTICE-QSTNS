import java .util.*;

public class HashSetEasy1 {

    public static void getin(int[] arr1, int[] arr2){

        int x=0;
        HashSet<Integer> hash1=new HashSet<>();
        HashSet<Integer> hash2 = new HashSet<>();

        for(int i=0;i<arr1.length;i++)
        {
            hash1.add(arr1[i]);
        }
        for(int j=0;j<arr2.length;j++)
        {
            hash2.add(arr2[j]);
        }

        hash1.removeAll(hash2);

        if(hash1.isEmpty())
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("No");
        }

    }
    public static void main(String args[])
    {
        int [] a={1,2,3,5,6,3,1,7};
        int[] b={8,9,10};
        getin(a,b);
    }
}

