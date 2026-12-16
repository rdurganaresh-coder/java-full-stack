package leetcode.strings.lc_3223_minimum_length_of_string_after_operations.java;

// Problem: Minimum Length of String After Operations
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/minimum-length-of-string-after-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3223 - Minimum Length of String After Operations (Medium)
 *
 * You are given a string s.
 *
 * You can perform the following process on s any number of times:
 *
 * - Choose an index i in the string such that there is at least one character to the left of index i that
 * is equal to s[i], and at least one character to the right that is also equal to s[i].
 *
 * - Delete the closest occurrence of s[i] located to the left of i.
 *
 * - Delete the closest occurrence of s[i] located to the right of i.
 *
 * Return the minimum length of the final string s that you can achieve.
 *
 * Example 1:
 *
 * Input: s = "abaacbcbb"
 *
 * Output: 5
 *
 * Explanation:
 *
 * We do the following operations:
 *
 * - Choose index 2, then remove the characters at indices 0 and 3. The resulting string is s = "bacbcbb".
 *
 * - Choose index 3, then remove the characters at indices 0 and 5. The resulting string is s = "acbcb".
 *
 * Example 2:
 *
 * Input: s = "aa"
 *
 * Output: 2
 *
 * Explanation:
 *
 * We cannot perform any operations, so we return the length of the original string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2 * 10^5
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3223_MinimumLengthOfStringAfterOperations_Approach3 {

    public int minimumLength(String s) {
        int present = 0;
        int parity = 0;
        int placeValue;

        // Iterate through the string and update the present and parity bitmasks
        for (int k = 0; k < s.length(); k++) {
            // Calculate the bit position for the character
            placeValue = 1 << (s.charAt(k) - 'a');
            // Set the corresponding bit in the present bitmask
            present |= placeValue;
            // Toggle the corresponding bit in the parity bitmask
            parity ^= placeValue;
        }

        int totalLength = 0;

        // Process the present bitmask and check the parity bitmask to calculate
        // the minimum length
        while (present > 0) {
            // Clear the least significant bit in present
            placeValue = present & (present - 1);
            // If the corresponding parity bit is set, it indicates an odd
            // occurrence, so add 1
            totalLength += 2 - ((parity & (present - placeValue)) != 0 ? 1 : 0);
            present = placeValue;
        }

        return totalLength;
    }
}
