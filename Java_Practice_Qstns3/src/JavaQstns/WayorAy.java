package JavaQstns;

public class WayorAy {

    public static void main(String[] args) {

        String s="CLPRTAJAYEAT";
        String str="";
        String ev="";
        String odd="";
        String oe="";
        for(int i=0;i<s.length();i++)
        {
            if (s.charAt(i) == 'E' || s.charAt(i) == 'A' || s.charAt(i) == 'I' || s.charAt(i) == 'O' || s.charAt(i) == 'U')
            {
                if(i==0)
                {
                    str = s + "WAY";
                    break;
                }
                else
                {
                    str=s.substring(i)+s.substring(0,i)+"AY";
                    break;
                }
            }


        }
        System.out.println(str);


    }
}
