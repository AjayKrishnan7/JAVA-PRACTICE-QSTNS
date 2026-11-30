package JavaQstns;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class OddPos {

    public static void main(String[] args)
    {
        int c=0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size");
        int n = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
//        HashMap<Integer, Integer> map = new HashMap<>();
//        LinkedHashSet<Integer> set=new LinkedHashSet<>();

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
            if(arr.get(i)%2!=0)
            {
                continue;
            }
            else
            {
                a.add(arr.get(i));
            }
        }
        System.out.println(a);

        for(int i=0;i<a.size();i++)
        {
            if(i%2!=0)
            {
                b.add(a.get(i));
            }
        }

        System.out.println(b);

    }

}

