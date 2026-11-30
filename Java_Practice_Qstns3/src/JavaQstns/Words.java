package JavaQstns;

import java.util.Scanner;

public class Words {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        s = s.toLowerCase();

        int c = 0;
        int v = 0;
        String r="";
        String rev="";
        String str="";


        for (int i = 0; i < s.length(); i++)
        {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
                v = v + 1;
            }
            else
            {
                if (s.charAt(i) == ' ')
                {
                    continue;

                }
                else
                {
                    c = c + 1;
                }
            }
        }

    }
}