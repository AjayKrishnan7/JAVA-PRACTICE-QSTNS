public class EvenOdd {

    // write your method here
    static boolean isEven(int n) {
        // your code
        if(n%2==0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(isEven(4));
        System.out.println(isEven(7));
        System.out.println(isEven(0));
    }
}
