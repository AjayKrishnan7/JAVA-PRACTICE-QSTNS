public class SecondLargest {
    public static void main(String[] args) {
        int[] nums = {78,10, 45, 45, 70, 30, 22, 67, 67, 50};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int t= Integer.MIN_VALUE;
        // loop and track first and second largest
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]> first)
            {
                second=first;
                first=nums[i];
            }
            else
            {
                if((first>nums[i] && second<nums[i]))
                {
                    second=nums[i];
                }
            }
        }
        System.out.println("First largest: " + first);
        System.out.println("Second largest: " + second);
    
}
}
