package JavaQstns;

import java.util.HashMap;

public class FreqCount {
    public static void main(String[] args) {


        HashMap<Integer, Integer> map = new HashMap<>();
        int[] a = {1, 2, 2, 3, 1, 4, 2};

        for (int i = 0; i < a.length; i++) {
            if(map.containsKey(a[i]))
            {
                map.put(a[i],map.get(a[i])+1);
            }
            else {
                map.put(a[i],1);
            }
        }

        for(int key: map.keySet())
        {
            System.out.println(map.get(key));
        }

        for (int key : map.keySet()) {
            System.out.println(key + " :" + map.get(key));
        }


    }

}
