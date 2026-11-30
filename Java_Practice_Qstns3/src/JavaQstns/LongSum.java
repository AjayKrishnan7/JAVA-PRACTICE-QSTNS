package JavaQstns;

import java.util.HashMap;

public class LongSum {
    public static void main(String[] args) {

        int[] arr={10,5,2,7,1,9};
        int t=15;
        int mx=0;
        int s=0;
        HashMap<Integer, Integer> map= new HashMap<>();

        for(int i=0;i< arr.length;i++)
        {
            map.put(i,arr[i]);
        }

        for(int i=0;i< arr.length;i++)
        {
            s=0;
            for(int j=i;j<arr.length;j++)
            {
                s=s+map.get(j);
                if(s==t)
                {
                    int l=j-i+1;
                    if(l>mx)
                    {
                        mx=l;
                    }
                }
            }
        }
        System.out.println(mx);
    }
}
