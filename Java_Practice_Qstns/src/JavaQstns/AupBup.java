package JavaQstns;

import java.util.Scanner;

public class AupBup {

    public static void main(String[] args) {

        int c=0;
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        String A = sc.nextLine();
        String B = sc.nextLine();

        String s="";
        String str="";

        for(int i=0;i<n;i++)
        {
            if(Character.isUpperCase(A.charAt(i)))
            {
                s=s+A.charAt(i);
            }
        }
        for(int i=0;i<n;i++)
        {
            if(Character.isUpperCase(B.charAt(i)))
            {
                str=str+B.charAt(i);
            }
        }

        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)==str.charAt(i))
            {
                c=c+1;
            }
        }

        System.out.println(c);
    }
}
