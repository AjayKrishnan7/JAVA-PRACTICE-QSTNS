import java .util.*;

public class SmMissinPosInt {

    public static int getin(int[] arr)
    {
        
        HashSet<Integer> h1 = new HashSet<>();
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        
        int x=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>0)
            {
                h1.add(arr[i]);
            }
        }
        for(int k: h1)
        {
            a.add(k);
        }

        if(a.isEmpty())
        {
            x=1;
        }
        
        for(int j=0;j<a.size();j++)
        {
            if(j==a.size()-1)
            {
                x=a.get(j)+1;            
            }
            else{
                if(a.get(j)+1!=a.get(j+1))
                {
                    x=a.get(j)+1;
                    break;
                }
            }
        }
        return x;
    }
        
        

    public static void main(String[] args)
    {
        int[] a = {7,8,10,12};
        int g =getin(a);
        System.out.println(g);
    }
    
}
