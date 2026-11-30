package JavaQstns;

import java.util.Scanner;

public class Reverse {

    public static void main(String[] args )
    {
        int x=0;
        int s=0;
        int s1=0;

        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();

        int t=n;
        while(n>0)
        {
            x=n%10;
            s=s*10+x;
            s1=s1+x;
            n=n/10;

        }
        System.out.print("Sum of Digits:"+s1);
        System.out.print(" JavaQstns.Reverse:"+ s);

        if(t==s)
        {

            System.out.println("\n Palindrome: Yes ");
        }
        else
        {
            System.out.println();
            System.out.println("\n Palindrome: No ");
        }

    }

}
