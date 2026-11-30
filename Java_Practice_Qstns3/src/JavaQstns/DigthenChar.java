package JavaQstns;

public class DigthenChar {

    public static void main(String[] args) {

        String s="No26k Sou3n9d0";
        String str=" ";

        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                str=str+s.charAt(i);
            }
        }
        for(int i=0;i<s.length();i++) // or in else case another string add the characters and then concatinate it to get the final
        {
            if(!Character.isDigit(s.charAt(i)))
            {
                str=str+s.charAt(i);
            }
        }

        System.out.println(str);

    }
}
