package JavaQstns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaEven {
    public static void main(String[] args) {
        List<Integer> a= Arrays.asList(2,4,6,8);

        List<Integer> list =new ArrayList<>();

        double d= a.stream().filter(n->n%2==0).mapToInt(n->n).average().getAsDouble();
        System.out.println(d);


    }
}
