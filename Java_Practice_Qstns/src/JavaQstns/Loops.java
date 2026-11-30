package JavaQstns;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int f=1;
        int fact=1;
        int fa=1;
        int n=sc.nextInt();

        for(int i=1;i<=n;i++)
        {
            f=f*i;
        }
        System.out.println(f);

        int x=n;

        while(n>0)
        {
            fact=fact*n;
            n--;
        }
        System.out.println(fact);


        do
        {
            if(x==0)
            {
                break;
            }
            else if(x%2==0)
            {
                fa=fa*x;

            }
            x--;
        }while(x>0);
        System.out.println(fa);
    }
}
