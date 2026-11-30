import mycalculator.calculator;

public class calc {
    public static void main(String[] args)
    {
        calculator cal = new calculator();
        int n1=10;
        int n2=5;
        int a = cal.add(n1,n2);
        int s = cal.sub(n1,n2);
        int m = cal.mul(n1,n2);
        int d = cal.div(n1,n2);
        System.out.println(a);
        System.out.println(s);
        System.out.println(m);
        System.out.println(d);

    }
}
