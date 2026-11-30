package JavaQstns;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class LinkedHash {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int[] k=new int[3];
        int[] v=new int[3];
        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();

        for(int i=0;i<3;i++)
        {
            k[i]=sc.nextInt();
            v[i]=sc.nextInt();
            map.put(k[i],v[i]);
        }

        map.remove(x);

        for(int p : map.keySet())
        {
            System.out.println("Key: "+p+" Values: "+map.get(p));
        }
    }

}
