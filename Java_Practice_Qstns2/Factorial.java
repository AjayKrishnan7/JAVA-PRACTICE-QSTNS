public class Factorial {

    static long factorial(int n) {
        // your code here
        int f=1;
        while(n!=0)
        {
            f=f*n;
            n=n-1;
        }
        return f;
    }

    public static void main(String[] args) {
        System.out.println("0! = " + factorial(0));
        System.out.println("5! = " + factorial(5));
        System.out.println("7! = " + factorial(7));
    }
}
