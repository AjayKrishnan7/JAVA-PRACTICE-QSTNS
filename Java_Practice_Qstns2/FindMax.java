public class FindMax {
    public static void main(String[] args) {
        int[] numbers = {34, 7, 89, 23, 56, 12, 91, 45};
        int max = numbers[0];
        int maxIndex = 0;
        // loop through array starting at index 1
        // update max and maxIndex when larger value found
        for(int i=1;i<numbers.length;i++)
        {
            if(max<numbers[i])
            {
                max=numbers[i];
                maxIndex= i;
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Index: " + maxIndex);
    }
}
