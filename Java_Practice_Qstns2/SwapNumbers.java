public class SwapNumbers {
    public static void main(String[] args) {
        int a = 15, b = 42;
        System.out.println("Before: a=" + a + ", b=" + b);
        // swap using arithmetic only — no temp variable
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After:  a=" + a + ", b=" + b);
    }
}
