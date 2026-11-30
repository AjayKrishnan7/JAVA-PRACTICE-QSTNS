package JavaQstns;

public class recursive {

    static int factorial(int n)
    {
        if(n<=1)
        {
            return 1;
        }
        else
        {
            return n*factorial(n-1);
        }
    }

    static int power(int base, int exp)
    {
        if(exp<=1)
        {
            return base;
        }
        else
        {
            return base*power(base,exp-1);
        }

    }

    static int gcd(int a , int b)
    {
        if(b==0)
        {
            return a;
        }
        else
        {
            return gcd(b,a%b);
        }
    }

    public static void main(String[] args) {



        int x=factorial(5);
        int y=power(3,10);
        int z=gcd(48,18);

        System.out.println((x));
        System.out.println(y);
        System.out.println(z);
    }

}
