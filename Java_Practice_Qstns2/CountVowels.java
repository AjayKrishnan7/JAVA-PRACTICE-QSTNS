

    public class CountVowels {
    public static void main(String[] args) {
        String text = "Java Programming is Fun!";
        int count = 0;
        // loop through each character
        // check if it is a vowel and increment count
        text.toLowerCase();
        for(int i=0;i<text.length();i++)
        {
            if(text.charAt(i)=='a' || text.charAt(i)=='e' || text.charAt(i)=='i' || text.charAt(i)=='o' || text.charAt(i)=='u')
            {
                count=count+1;
            }
        }
        System.out.println("Vowel count: " + count);
    }
}

    

