import java .util.*;

public class HashSetM1
{
    public static int getin(int[] arr)
    {
        int x=0;
        HashSet<Integer> h1 = new HashSet<Integer>();

        for(int i=0; i<arr.length;i++)
        {
            if(h1.contains(arr[i]))
            {
                x=arr[i];
                break;
            }
            else
            {
                h1.add(arr[i]);
            }
        }

        return x;
    }
    public static void main(String args[])
    {
        int[] arr={10,5,3,4,3,5,6};
        int g=getin(arr);
        System.out.print(g);
    }
}