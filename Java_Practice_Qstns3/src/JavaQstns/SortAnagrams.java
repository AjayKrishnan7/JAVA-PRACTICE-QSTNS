package JavaQstns;

import java.util.*;

public class SortAnagrams {

    public static void main(String[] args) {

        String[] arr={"eat","tea","tan","ate","nat","bat"};
        HashMap<String, ArrayList<String> > map= new HashMap<>();
        String key="";


        for(int i=0;i<arr.length;i++)
        {
            char[] ch=arr[i].toCharArray();
            Arrays.sort(ch);
            key=new String(ch);
            if(!map.containsKey(key))
            {
                map.put(key, new ArrayList<>());
                map.get(key).add(arr[i]);
            }
            else
            {
                map.get(key).add(arr[i]);
            }
        }

       for(ArrayList<String> k: map.values())
       {
           Collections.sort(k);
           System.out.println(k);
       }


    }

}
