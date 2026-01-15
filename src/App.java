import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Given a list of non-negative integers nums, arrange them such that they form
         * the largest number and return it.
         * 
         * Since the result may be very large, so you need to return a string instead of
         * an integer.
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: nums = [10,2]
         * Output: "210"
         * 
         * Example 2:
         * 
         * Input: nums = [3,30,34,5,9]
         * Output: "9534330"
         * 
         */
        System.out.println("Hello, World!");
        int[] nums = { 3, 30, 34, 5, 9 };
        Solution solution = new Solution();
        String result = solution.largestNumber(nums);
        System.out.println("The given numbers are: " + Arrays.toString(nums)
                + " and the biggest possible number from it is: " + result);
    }
}
