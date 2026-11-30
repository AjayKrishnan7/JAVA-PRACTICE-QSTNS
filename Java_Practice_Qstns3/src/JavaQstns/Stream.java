package JavaQstns;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;
import java.util.stream.Collectors;

public class Stream {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        List<String> list= new ArrayList<>();

        for(int i=0; i<n;i++)
        {
            String temp=sc.nextLine();
            list.add(temp);
        }

        StringJoiner sj=new StringJoiner("-");

        List<String> newstr = list.stream().filter(e->(e.length()%3==0) || (e.length()%4==0)).collect(Collectors.toList());

      for(int i=0; i<newstr.size();i++){
            sj.add(newstr.get(i));
        }
        System.out.println(sj);

    }



}
