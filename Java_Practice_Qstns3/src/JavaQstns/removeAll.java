package JavaQstns;

import java.util.*;

public class removeAll {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();

        HashSet<Integer> hash1=new HashSet<>();
        HashSet<Integer> hash2=new HashSet<>();

        for(int i=0;i<n;i++)
        {
            int temp=sc.nextInt();
            hash1.add(temp);
        }
        for(int i=0;i<n;i++)
        {
            int temp=sc.nextInt();
            hash2.add(temp);
        }
        System.out.println("HASH 1: "+hash1);
        System.out.println("HASH 2: "+hash2);
        hash1.removeAll(hash2);
        System.out.println("Before: "+hash1);
        int max=Collections.max(hash1);
        int min=Collections.min(hash1);
        int s=max+min;
        System.out.println("Sum is: "+s);
        hash1.add(s);
        System.out.println("After: "+hash1);

    }

}
