package leetcode.backtracking.lc_2698_find_the_punishment_number_of_an_integer.java;

// Problem: Find the Punishment Number of an Integer
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-the-punishment-number-of-an-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2698 - Find the Punishment Number of an Integer (Medium)
 *
 * Given a positive integer n, return the punishment number of n.
 *
 * The punishment number of n is defined as the sum of the squares of all integers i such that:
 *
 * - 1 <= i <= n
 *
 * - The decimal representation of i * i can be partitioned into contiguous substrings such that the sum of
 * the integer values of these substrings equals i.
 *
 * Example 1:
 *
 * Input: n = 10
 * Output: 182
 * Explanation: There are exactly 3 integers i in the range [1, 10] that satisfy the conditions in the statement:
 * - 1 since 1 * 1 = 1
 * - 9 since 9 * 9 = 81 and 81 can be partitioned into 8 and 1 with a sum equal to 8 + 1 == 9.
 * - 10 since 10 * 10 = 100 and 100 can be partitioned into 10 and 0 with a sum equal to 10 + 0 == 10.
 * Hence, the punishment number of 10 is 1 + 81 + 100 = 182
 *
 * Example 2:
 *
 * Input: n = 37
 * Output: 1478
 * Explanation: There are exactly 4 integers i in the range [1, 37] that satisfy the conditions in the statement:
 * - 1 since 1 * 1 = 1.
 * - 9 since 9 * 9 = 81 and 81 can be partitioned into 8 + 1.
 * - 10 since 10 * 10 = 100 and 100 can be partitioned into 10 + 0.
 * - 36 since 36 * 36 = 1296 and 1296 can be partitioned into 1 + 29 + 6.
 * Hence, the punishment number of 37 is 1 + 81 + 100 + 1296 = 1478
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution2698_FindThePunishmentNumberOfAnInteger_Approach2 {

    public boolean canPartition(String stringNum, int target) {
        // Valid Partition Found
        if (stringNum.isEmpty() && target == 0) {
            return true;
        }

        // Invalid Partition Found
        if (target < 0) {
            return false;
        }

        // Recursively check all partitions for a valid partition
        for (int index = 0; index < stringNum.length(); index++) {
            String left = stringNum.substring(0, index + 1);
            String right = stringNum.substring(index + 1);
            int leftNum = Integer.parseInt(left);

            if (canPartition(right, target - leftNum)) {
                return true;
            }
        }
        return false;
    }

    public int punishmentNumber(int n) {
        int punishmentNum = 0;

        // Iterate through numbers in range [1, n]
        for (int currentNum = 1; currentNum <= n; currentNum++) {
            int squareNum = currentNum * currentNum;

            // Check if valid partition can be found and add squared number if so
            if (canPartition(Integer.toString(squareNum), currentNum)) {
                punishmentNum += squareNum;
            }
        }
        return punishmentNum;
    }
}
