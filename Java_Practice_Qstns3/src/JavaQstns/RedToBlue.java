package JavaQstns;

public class RedToBlue {
    public static void main(String[] args) {

        String s="A RED SEED ";
       String str="";
       String sis="";

        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c!=' ')
            {
                str=str+c;
            }
            else
            {
                if(str.equals("RED"))
                {
                    sis=sis+"BLUE"+" ";
                }
                else
                {
                    sis = sis + str + " ";

                }
                str = "";
            }
        }
        System.out.println(sis);
    }
}
