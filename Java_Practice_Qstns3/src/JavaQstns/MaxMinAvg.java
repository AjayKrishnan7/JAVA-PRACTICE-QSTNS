package JavaQstns;

import java .util.*;

public class MaxMinAvg {

    public static void main(String[] args) {


        Scanner sc=new Scanner(System.in);
        System.out.print("N= ");
        int n=sc.nextInt();
        int s=0;
        float d=0;
        int ab=0;
        int c=0;
        int max=0;
        int min=0;
        int[] a=new int[n];

        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
            s=s+a[i];
        }
        d=(float)s/n;

        for(int l=0;l<a.length;l++)
        {
            if(a[l]>d)
            {
                c=c+1;
            }
        }

        for(int j=0;j<n;j++)
        {
            for(int k=j;k<n-1;k++)
            {
                if(a[j]>a[k+1])
                {
                    int temp=a[j];
                    a[j]=a[k+1];
                    a[k+1]=temp;
                }
            }
        }
        max=a[a.length-1];
        min=a[0];
        System.out.print("Max: "+max);
        System.out.print(" Min: "+min);
        System.out.print(" Average: "+d);
        System.out.print(" Above average: "+c);
        System.out.print(" Sorted: ");
        for(int p=0;p<n;p++)
        {
            System.out.print(a[p]+" ");
        }


    }
}
