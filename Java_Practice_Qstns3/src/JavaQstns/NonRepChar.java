package JavaQstns;

import java.util.HashMap;

public class NonRepChar {

    public static void main(String[] args) {

        HashMap<Character, Integer> map = new HashMap<>();
        String s = "abbdaecfghikff";

        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            } else {
                map.put(s.charAt(i), 1);
            }
        }


        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) {
                System.out.println("First NP: " + s.charAt(i));
                break;
            }
//        for(Character k :map.keySet())
//        {
//            if(map.get(k)==1)    Wont work since keySet() uses random values.
//            {
//                System.out.println("First NP: "+k);
//                break;
//            }
//
//        }

        }
    }
}
