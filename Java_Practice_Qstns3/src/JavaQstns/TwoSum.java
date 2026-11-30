package JavaQstns;

import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {

        int[] a = {2, 15, 11, 7,4,3,9,8};
        int t = 15;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<a.length;i++)
        {
            map.put(i,a[i]);
        }

        for(int i=0;i< a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                if(map.get(i)+map.get(j)==t)
                {
                    System.out.println("["+i+","+j+"]");

                }
            }

        }

    }

}
