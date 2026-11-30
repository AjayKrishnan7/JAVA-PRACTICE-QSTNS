package JavaQstns;

import java.util.Scanner;

public class SubString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] str=s.split(" ");

        if (str.length!=3) {
            System.out.println("Invalid input");
        }

        else if (str[0].startsWith(str[1]) && str[0].endsWith(str[2]))
        {
            System.out.println("Valid");
        }
        else
        {
            System.out.println("Not Valid");
        }
    }

}
