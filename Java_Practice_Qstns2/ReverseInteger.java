import java .util.*;

public class ReverseInteger {
    public static void main(String[] args) {
        int n =12345;
        int a=0;
        int x=n;
        int c=-1;
        int reversed = 0;
        int r=0;
        // while n > 0, extract last digit and build reversed
        while(x>0)
        {
            r=x%10;
            c=c+1;
            x=x/10;
        }
        while(n>0)
        {
            a=n%10;
            reversed=reversed+a*(int)((Math.pow(10,c)));
            c=c-1;
            n= n/10;
        }
        System.out.println("Reversed: " + reversed);
    }
}
