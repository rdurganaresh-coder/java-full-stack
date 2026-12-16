package leetcode.math_bits.lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k.java;

// Problem: Check If a String Contains All Binary Codes of Size K
// Approach 3/3: 🔥Naruto's Way | See It in Action 🔥
// Source: https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1461 - Check If a String Contains All Binary Codes of Size K (Medium)
 *
 * Given a binary string s and an integer k, return true if every binary code of length k is a substring of
 * s. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "00110110", k = 2
 * Output: true
 * Explanation: The binary codes of length 2 are "00", "01", "10" and "11". They can be all found as
 * substrings at indices 0, 1, 3 and 2 respectively.
 *
 * Example 2:
 *
 * Input: s = "0110", k = 1
 * Output: true
 * Explanation: The binary codes of length 1 are "0" and "1", it is clear that both exist as a substring.
 *
 * Example 3:
 *
 * Input: s = "0110", k = 2
 * Output: false
 * Explanation: The binary code "00" is of length 2 and does not exist in the array.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^5
 *
 * - s[i] is either '0' or '1'.
 *
 * - 1 <= k <= 20
 */
public class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3 {
    public boolean hasAllCodes(String s, int k) {
        Set<String> seen = new HashSet<>();
        int target = 1 << k; // 2^k

        for (int i = 0; i <= s.length() - k; i++) {
            String substring = s.substring(i, i + k);
            seen.add(substring);
            if (seen.size() == target) {
                return true;
            }
        }

        return seen.size() == target;
    }
}
