public class Fibonacci{

    static void printFibonacci(int n) {
        int a = 0, b = 1;
        // print first n terms using a loop
        // use System.out.print() to stay on one line
        System.out.print(a+" ");
        System.out.print(b+" ");
        
            for(int i=2;i<n;i++)
            {
                int c=a+b;
                
                a=b;
                b=c;
                System.out.print(c+" ");
            }

    }

    public static void main(String[] args) {
        printFibonacci(8);
    }
}
