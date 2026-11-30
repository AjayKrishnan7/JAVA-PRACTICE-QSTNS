package JavaQstns;

import java.util.Scanner;

public class UpperCase {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String");
       String s=sc.nextLine();

       String str="";

       for(int i=0;i<s.length();i++)
       {
           if(Character.isUpperCase(s.charAt(i)))
           {
               str=str+s.charAt(i);
           }
           else {
               str=str+Character.toUpperCase(s.charAt(i));
           }
       }
        System.out.println(str);
    }

}
