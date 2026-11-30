package JavaQstns;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class RemovX {

    public static void main(String[] args)
    {
        int c=0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size");
        int n = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> a = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        System.out.println("Enter numbers");
        int k=0;
        for (int i = 0; i < n; i++)
        {
            int temp=sc.nextInt();
            arr.add(temp);
        }

        System.out.println(arr);

        for(int i=0;i<arr.size();i++)
        {
            if(arr.get(i)%2==0)
            {
                continue;
            }
            else
            {
                if(map.get(arr.get(i))==null) {
                    map.put(arr.get(i), 1);
                }
                else
                {
                    map.put(arr.get(i),map.get(arr.get(i))+1);
                }
            }
        }
        System.out.println(map);
        System.out.println(map.size());

        System.out.println("After array:" );

        for(int m : map.keySet())
        {
            if(map.get(m)%2==0)
            {
                a.add(m);
                c=c+1;
            }
        }

        for(int m : a)
        {
            map.remove(m);
        }
        for(int m: map.keySet())
        {
            System.out.println("Key: " +m);
        }
        System.out.println("After size: ");
        System.out.println(c);
    }

}
