package JavaQstns;

import java.util.Scanner;

public class Prime {

    public static boolean isPrime(int n)
    {
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            {

                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter:");
        int n1=sc.nextInt();
        boolean g=isPrime(n1);
        int s=0;
        if(g==true)
        {
            System.out.println(n1+ " Is JavaQstns.Prime");
        }
        if(g==false)
        {
            System.out.println(n1+ " Is Not JavaQstns.Prime");
        }

        for(int i=2;i<=100;i++)
        {
            if(isPrime(i))
            {
                System.out.print(i+" ");
                s=s+i;
            }
        }
        System.out.print(" Sum:"+s);
    }
}
