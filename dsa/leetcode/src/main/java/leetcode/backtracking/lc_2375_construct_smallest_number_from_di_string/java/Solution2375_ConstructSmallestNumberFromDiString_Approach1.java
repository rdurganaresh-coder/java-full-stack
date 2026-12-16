package leetcode.backtracking.lc_2375_construct_smallest_number_from_di_string.java;

// Problem: Construct Smallest Number From DI String
// Approach 1/3: Official Editorial #1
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
public class Solution2375_ConstructSmallestNumberFromDiString_Approach1 {

    // Check if the current sequence matches the pattern of 'I' and 'D'
    private boolean check(String sequence, String pattern) {
        for (int index = 0; index < pattern.length(); index++) {
            if (pattern.charAt(index) == 'I') {
                // Ensure the sequence is in increasing order at 'I' positions
                if (sequence.charAt(index) > sequence.charAt(index + 1)) {
                    return false;
                }
            } else {
                // Ensure the sequence is in decreasing order at 'D' positions
                if (sequence.charAt(index) < sequence.charAt(index + 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public String smallestNumber(String pattern) {
        int patternLength = pattern.length();
        char[] numberSequence = new char[patternLength + 1];

        // Create a sequence of numbers from '1' to 'n+1'
        for (int position = 0; position <= patternLength; position++) {
            numberSequence[position] = (char) ('1' + position);
        }

        // Generate permutations and check for the correct pattern
        while (!check(new String(numberSequence), pattern)) {
            if (!findNextPermutation(numberSequence)) {
                break;
            }
        }

        return new String(numberSequence);
    }

    // Custom implementation of the next permutation function
    private boolean findNextPermutation(char[] numberSequence) {
        int lastIncreasingIndex = numberSequence.length - 2;

        // Find the rightmost character smaller than its next character
        while (
            lastIncreasingIndex >= 0 &&
            numberSequence[lastIncreasingIndex] >=
            numberSequence[lastIncreasingIndex + 1]
        ) {
            lastIncreasingIndex--;
        }
        if (lastIncreasingIndex == -1) return false;

        // Find the rightmost character greater than numberSequence[lastIncreasingIndex]
        // and swap
        int swapIndex = numberSequence.length - 1;
        while (
            numberSequence[swapIndex] <= numberSequence[lastIncreasingIndex]
        ) {
            swapIndex--;
        }
        swapCharacters(numberSequence, lastIncreasingIndex, swapIndex);

        // Reverse the suffix to get the next lexicographically smallest permutation
        reverseSuffix(
            numberSequence,
            lastIncreasingIndex + 1,
            numberSequence.length - 1
        );
        return true;
    }

    private void swapCharacters(char[] array, int firstIdx, int secondIdx) {
        char temp = array[firstIdx];
        array[firstIdx] = array[secondIdx];
        array[secondIdx] = temp;
    }

    private void reverseSuffix(char[] array, int startIdx, int endIdx) {
        while (startIdx < endIdx) {
            swapCharacters(array, startIdx, endIdx);
            startIdx++;
            endIdx--;
        }
    }
}
