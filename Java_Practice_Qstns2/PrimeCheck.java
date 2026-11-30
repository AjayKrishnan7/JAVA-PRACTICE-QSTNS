public class PrimeCheck {

    static boolean isPrime(int n) {
        // numbers less than 2 are not prime
        // loop from 2 to sqrt(n) and check divisibility
        int c=0;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%i==0)
            {
                c=c+1;
                
            }
        }
        if(c>0)
        {
            return false;
        }
        else
        {
            return true;
        }
    }
    

    public static void main(String[] args) {
        System.out.println("2  is prime: " + isPrime(2));
        System.out.println("9  is prime: " + isPrime(9));
        System.out.println("13 is prime: " + isPrime(13));
        System.out.println("25 is prime: " + isPrime(25));
    }
}
