
public class TempConverter {
    public static void main(String[] args) {
        double c = 37.0;
        // declare: double fahrenheit
        double f=(c*9/5)+32;
        // declare: boolean isHot
        boolean isHot;
        if(f>100)
        {
            isHot=true;
        }
        else
        {
            isHot=false;
        }
        // print celsius, fahrenheit, isHot
        System.out.println("Celsius :"+c);
        System.out.println("Fahrenheit :"+f);
        System.out.println("is Hot :"+isHot);
    }
}
