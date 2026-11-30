package JavaQstns;

import java.util.Scanner;

public class FibSEven {

    public static void getin(int n)
    {
        int a=0;
        int b=1;
        int s=1;
        int c=0;
        int x=1;
        if(n==0)
        {
            System.out.println("0");
        }
        if(n==1)
        {
            System.out.println("0");
        }
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(int i=2;i<n;i++)
        {
            c=a+b;
            if(c%2==0)
            {
                x=x+1;
            }
            s=s+c;
            a=b;
            b=c;
            System.out.print(c+" ");
        }
        System.out.print(" Sum : "+s);
        System.out.print(" Even : "+x);


    }

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.print("N = ");
        int n=sc.nextInt();
        getin(n);


    }
}
