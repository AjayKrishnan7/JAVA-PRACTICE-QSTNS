package JavaQstns;

public class Fibo {
    public static void main(String[] args) {

        int[] x=fibonocci(5);
        for(int i=0;i<x.length;i++)
        {
            System.out.println(x[i]);
        }
    }

    public static int[] fibonocci(int n)
    {
        int n1=0;
        int n2=1;
        int n3;
        int[] arr=new int[n];


        if (n == 0) {
            return new int[0];
        }

        arr[0] = 0;


        if (n > 1) {

            arr[1] = 1;
            for (int i = 2; i < n; i++) {
                n3 = n1 + n2;
                arr[i] = n3;
                n1 = n2;
                n2 = n3;

            }
        }
        return arr;
    }
}
