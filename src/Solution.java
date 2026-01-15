
import java.util.Arrays;
import java.util.Comparator;

public class Solution {

    public String largestNumber(int[] nums) {
        /**
         * Convert int array into a string array so we can sort later.
         */
        String[] asStrs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            asStrs[i] = String.valueOf(nums[i]);
        }
        /**
         * We use String comparator as it has O(nlogn) time complexity. If we implement
         * it by ourselves, it can cost us O(n²).
         */
        Arrays.sort(asStrs, new Comparator<String>() {
            public int compare(String a, String b) {
                /**
                 * This comparison is done in this manner as if given two numbers: 2,10
                 * we need to compare not only 2+10=210
                 * but also 10+2=102
                 * NOTE: two digit (or more) are not broken down into single digits. Hence '10'
                 * in the example above remains '10' and does not become '1' and '0'
                 */
                String order1 = a + b;
                String order2 = b + a;
                return order2.compareTo(order1);
            }
        });

        /**
         * Edge case: If, after being sorted, the largest number remains 0, then we
         * return 0.
         */
        if (asStrs[0].equals("0")) {
            return "0";
        }
        /**
         * build largest number from sorted array
         */
        StringBuilder largestNumberStr = new StringBuilder();
        for (String numAsStr : asStrs) {
            largestNumberStr.append(numAsStr);
        }
        return largestNumberStr.toString();
    }

}
