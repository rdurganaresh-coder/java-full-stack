package leetcode.dp.lc_1449_form_largest_integer_with_digits_that_add_up_to_target.java;

// Problem: Form Largest Integer With Digits That Add up to Target
// Approach 1/3: Simple Java DP + Greedy backtracking
// Source: https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1449 - Form Largest Integer With Digits That Add up to Target (Hard)
 *
 * Given an array of integers cost and an integer target, return the maximum integer you can paint under the
 * following rules:
 *
 * - The cost of painting a digit (i + 1) is given by cost[i] (0-indexed).
 *
 * - The total cost used must be equal to target.
 *
 * - The integer does not have 0 digits.
 *
 * Since the answer may be very large, return it as a string. If there is no way to paint any integer given
 * the condition, return "0".
 *
 * Example 1:
 *
 * Input: cost = [4,3,2,5,6,7,2,5,5], target = 9
 * Output: "7772"
 * Explanation: The cost to paint the digit '7' is 2, and the digit '2' is 3. Then cost("7772") = 2*3+ 3*1 =
 * 9. You could also paint "977", but "7772" is the largest number.
 * Digit    cost
 *   1  ->   4
 *   2  ->   3
 *   3  ->   2
 *   4  ->   5
 *   5  ->   6
 *   6  ->   7
 *   7  ->   2
 *   8  ->   5
 *   9  ->   5
 *
 * Example 2:
 *
 * Input: cost = [7,6,5,5,5,6,8,7,8], target = 12
 * Output: "85"
 * Explanation: The cost to paint the digit '8' is 7, and the digit '5' is 5. Then cost("85") = 7 + 5 = 12.
 *
 * Example 3:
 *
 * Input: cost = [2,4,6,2,4,6,4,4,4], target = 5
 * Output: "0"
 * Explanation: It is impossible to paint any integer with total cost equal to target.
 *
 * Constraints:
 *
 * - cost.length == 9
 *
 * - 1 <= cost[i], target <= 5000
 */
public class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1 {
    public String largestNumber(int[] cost, int target) {
        // Initialize memoization structure
        // dp[i] indicates the maximum digits to paint at total cost i
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MIN_VALUE);

        // Base case as cost[i] >= 1
        dp[0] = 0;

        // DP to find maximum length of digits at target
        for (int i = 1; i <= target; i++) {
            for (int j = 0; j < 9; j++) {
                if (i >= cost[j]) {
                    dp[i] = Math.max(dp[i], dp[i - cost[j]] + 1);
                }
            }
        }

        // Edge case where the target budget cannot be spent perfectly
        if (dp[target] < 0) {
            return "0";
        }

        // Greedily walk backward from target to collect the largest digits since now we know the max lengths
        StringBuilder sb = new StringBuilder();
        int currentBudget = target;

        while (currentBudget > 0) {
            for (int i = 8; i >= 0; i--) {
                // Check if this digit is afforable without compromising the potential max length of the answer
                if (currentBudget >= cost[i] && dp[currentBudget] == dp[currentBudget - cost[i]] + 1) {
                    sb.append(i + 1);
                    currentBudget -= cost[i];
                    break;
                }
            }
        }

        return sb.toString();
    }
}
