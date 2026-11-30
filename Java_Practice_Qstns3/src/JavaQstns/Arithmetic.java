package JavaQstns;

import java.util.Scanner;

public class Arithmetic {

    public static double add(int n1,int n2)
    {
        double x=n1+n2;
        return x;
    }
    public static double sub(int n1,int n2)
    {
        double x=n1-n2;
        return x;
    }

    public static double mul(int n1,int n2)
    {
        double x=n1*n2;
        return x;
    }

    public static double div(int n1,int n2)
    {
        if(n1!=0)
        {
            double x = n1 / n2;
            return x;
        }
        else
        {
            double x=0;
            return x;
        }


    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter");
        String s1= sc.next();
        String s2= sc.next();
        String s= sc.next();

        int n1= Integer.parseInt(s1);
        int n2= Integer.parseInt(s1);



        if(s.equals("+"))
        {
            System.out.print("Result :" + " "+add(n1,n2));
        }
        if(s.equals("-"))
        {
            System.out.print("Result :" + " "+sub(n1,n2));
        }

        if(s.equals("*"))
        {
            System.out.print("Result :" + " "+mul(n1,n2));
        }

        if(s.equals("/"))
        {
            if(div(n1,n2)==0)
            {
                System.out.print("Error: Division by zero!" );
            }
            else {
                System.out.print("Result :" + " "+div(n1,n2));
            }


        }

    }

}
