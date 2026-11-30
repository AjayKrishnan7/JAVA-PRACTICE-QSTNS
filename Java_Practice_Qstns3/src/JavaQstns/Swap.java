package JavaQstns;

public class Swap {
    public static void main(String[] args) {

        String str = "int thef boxd ";
        String s = "";
        String sf="";

        for (int i = 0; i < str.length(); i++)
        {
            char c=str.charAt(i);
            if(c!=' ')
            {
                s=s+c;
            }
            else
            {
                char f=s.charAt(0);
                char l=s.charAt(s.length()-1);
                String m=s.substring(1,s.length()-1);
                sf =sf+ l+m+f+" ";
                s="";
            }
        }
        System.out.println(sf);

    }
}
