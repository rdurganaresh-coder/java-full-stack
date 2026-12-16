package leetcode.arrays.lc_2094_finding_3_digit_even_numbers.java;

// Problem: Finding 3-Digit Even Numbers
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/finding-3-digit-even-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2094 - Finding 3-Digit Even Numbers (Easy)
 *
 * You are given an integer array digits, where each element is a digit. The array may contain duplicates.
 *
 * You need to find all the unique integers that follow the given requirements:
 *
 * - The integer consists of the concatenation of three elements from digits in any arbitrary order.
 *
 * - The integer does not have leading zeros.
 *
 * - The integer is even.
 *
 * For example, if the given digits were [1, 2, 3], integers 132 and 312 follow the requirements.
 *
 * Return a sorted array of the unique integers.
 *
 * Example 1:
 *
 * Input: digits = [2,1,3,0]
 * Output: [102,120,130,132,210,230,302,310,312,320]
 * Explanation: All the possible integers that follow the requirements are in the output array.
 * Notice that there are no odd integers or integers with leading zeros.
 *
 * Example 2:
 *
 * Input: digits = [2,2,8,8,2]
 * Output: [222,228,282,288,822,828,882]
 * Explanation: The same digit can be used as many times as it appears in digits.
 * In this example, the digit 8 is used twice each time in 288, 828, and 882.
 *
 * Example 3:
 *
 * Input: digits = [3,7,5]
 * Output: []
 * Explanation: No even integers can be formed using the given digits.
 *
 * Constraints:
 *
 * - 3 <= digits.length <= 100
 *
 * - 0 <= digits[i] <= 9
 */
public class Solution2094_Finding3DigitEvenNumbers_Approach2 {

    public int[] findEvenNumbers(int[] digits) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();
        // Count the number of occurrences of each number in the integer array
        for (int d : digits) {
            freq.put(d, freq.getOrDefault(d, 0) + 1);
        }
        // Enumerate all three-digit even numbers
        for (int i = 100; i < 1000; i += 2) {
            Map<Integer, Integer> freq1 = new HashMap<>();
            int num = i;
            // Count the frequency of each digit of the current even number
            while (num > 0) {
                int d = num % 10;
                freq1.put(d, freq1.getOrDefault(d, 0) + 1);
                num /= 10;
            }
            // Check if the conditions are met
            boolean isValid = true;
            for (Map.Entry<Integer, Integer> entry : freq1.entrySet()) {
                if (freq.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                res.add(i);
            }
        }
        // Convert to array
        int[] result = new int[res.size()];
        for (int j = 0; j < res.size(); j++) {
            result[j] = res.get(j);
        }
        return result;
    }
}
