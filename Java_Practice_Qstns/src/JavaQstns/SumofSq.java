package JavaQstns;

public class SumofSq {
    public static void main(String[] args) {

        int s=0;
        int[] arr={};

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0 && arr[i]%4==0)
            {
                s=s+arr[i]*arr[i];
            }
        }

    }
}
