package JavaQstns;

public class Weather {

    double[] temp;

    Weather(double[] temp)
    {
        this.temp=temp;
    }

    public double getHTemp()
    {
        double max=temp[0];
        for(int i=0;i<temp.length;i++)
        {
            if (temp[i]>max)
            {
                max = temp[i];
            }
        }
        return max;
    }

    public double getLTemp()
    {
        double min=temp[0];
        for(int i=0;i<temp.length;i++)
        {
            if (temp[i]<min)
            {
                min = temp[i];
            }
        }
        return min;
    }

    public double getAvgTemp()
    {
        double s=0;
        double avg=0;
        for(int i=0;i<temp.length;i++)
        {
            s=s+temp[i];
        }
        return avg=s/temp.length;
    }

//    public static void main(String[] args) {
//        Weather w=new Weather();
//        double x=w.getLTemp();
//    }
}
