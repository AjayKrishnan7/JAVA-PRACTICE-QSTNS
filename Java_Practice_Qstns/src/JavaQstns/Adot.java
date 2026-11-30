package JavaQstns;

import java.util.*;

public class Adot {
    public static String insertDotAfterA(String s) {
        // Write your code here
        // String str=s.replaceAll("a","a.");
        // return str                            Method using Builtin

        String str="";
        for(int i=0;i<s.length();i++)
        {
            char c= s.charAt(i);
            if(c!='a')
            {
                str=str+c;
            }
            else
            {
                str=str+"a.";
            }
        }
        return str;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String S = scan.nextLine();

        String result = insertDotAfterA(S);

        System.out.println(result);
    }
}
