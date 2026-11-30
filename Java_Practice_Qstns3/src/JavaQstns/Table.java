package JavaQstns;

import java .util.*;

public class Table {

    public static void main(String[] args) {

        String[] s ={"Ajay","Ali","Jam","Athul","Abhi"};
        Scanner sc=new Scanner(System.in);
        int[][] m=new int[5][3];
        int h=0;
        String name="";

        for(int i=0;i<5;i++) {

            int sum=0;

            for (int j = 0; j < 3; j++) {
                m[i][j] = sc.nextInt();
                sum = sum + m[i][j];
            }
            int avg = sum / 3;

            System.out.print(s[i] + " : Total: " + sum + " ");
            System.out.println(" Avg:" + avg);
            

        }

        for(int j=0;j<3;j++)
        {
            int max=0;
            int sum1 = 0;
           for(int i = 0; i < 5; i++)
           {
                if (m[i][j]>max)
                {
                    max=m[i][j];
                }
           }
           System.out.println(" Subject:"+ j+1 +" "+max);

        }


        for(int i=0;i<5;i++) {
           int sum1=0;
           for (int j = 0; j < 3; j++) {
               if(m[i][j] >sum1)
               {
                   sum1=sum1+m[i][j] ;
               }
               if(sum1>h)
               {
                  h=sum1;
                  name=s[i] ;
               }
           }

        }
         System.out.println(" Top Student:"+name);
    }
}













