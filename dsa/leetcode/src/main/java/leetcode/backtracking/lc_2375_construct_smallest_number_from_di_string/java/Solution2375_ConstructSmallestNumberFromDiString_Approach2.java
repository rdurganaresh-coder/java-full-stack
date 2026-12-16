package leetcode.backtracking.lc_2375_construct_smallest_number_from_di_string.java;

// Problem: Construct Smallest Number From DI String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/construct-smallest-number-from-di-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2375 - Construct Smallest Number From DI String (Medium)
 *
 * You are given a 0-indexed string pattern of length n consisting of the characters 'I' meaning increasing
 * and 'D' meaning decreasing.
 *
 * A 0-indexed string num of length n + 1 is created using the following conditions:
 *
 * - num consists of the digits '1' to '9', where each digit is used at most once.
 *
 * - If pattern[i] == 'I', then num[i] < num[i + 1].
 *
 * - If pattern[i] == 'D', then num[i] > num[i + 1].
 *
 * Return the lexicographically smallest possible string num that meets the conditions.
 *
 * Example 1:
 *
 * Input: pattern = "IIIDIDDD"
 * Output: "123549876"
 * Explanation:
 * At indices 0, 1, 2, and 4 we must have that num[i] < num[i+1].
 * At indices 3, 5, 6, and 7 we must have that num[i] > num[i+1].
 * Some possible values of num are "245639871", "135749862", and "123849765".
 * It can be proven that "123549876" is the smallest possible num that meets the conditions.
 * Note that "123414321" is not possible because the digit '1' is used more than once.
 *
 * Example 2:
 *
 * Input: pattern = "DDD"
 * Output: "4321"
 * Explanation:
 * Some possible values of num are "9876", "7321", and "8742".
 * It can be proven that "4321" is the smallest possible num that meets the conditions.
 *
 * Constraints:
 *
 * - 1 <= pattern.length <= 8
 *
 * - pattern consists of only the letters 'I' and 'D'.
 */
public class Solution2375_ConstructSmallestNumberFromDiString_Approach2 {

    public String smallestNumber(String pattern) {
        return String.valueOf(findSmallestNumber(pattern, 0, 0, 0));
    }

    // Recursively find the smallest number that satisfies the pattern
    private int findSmallestNumber(
        String pattern,
        int currentPosition,
        int usedDigitsMask,
        int currentNum
    ) {
        // Base case: return the current number when the whole pattern is processed
        if (currentPosition > pattern.length()) return currentNum;

        int result = Integer.MAX_VALUE;
        int lastDigit = currentNum % 10;
        boolean shouldIncrement =
            currentPosition == 0 || pattern.charAt(currentPosition - 1) == 'I';

        // Try all possible digits (1 to 9) that are not yet used and follow the pattern
        for (int currentDigit = 1; currentDigit <= 9; ++currentDigit) {
            if (
                (usedDigitsMask & (1 << currentDigit)) == 0 &&
                currentDigit > lastDigit == shouldIncrement
            ) result = Math.min(
                result,
                findSmallestNumber(
                    pattern,
                    currentPosition + 1,
                    usedDigitsMask | (1 << currentDigit),
                    currentNum * 10 + currentDigit
                )
            );
        }

        return result;
    }
}
