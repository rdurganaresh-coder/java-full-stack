package leetcode.strings.lc_0482_license_key_formatting.java;

// Problem: License Key Formatting
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/license-key-formatting/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #482 - License Key Formatting (Easy)
 *
 * You are given a license key represented as a string s that consists of only alphanumeric characters and
 * dashes. The string is separated into n + 1 groups by n dashes. You are also given an integer k.
 *
 * We want to reformat the string s such that each group contains exactly k characters, except for the first
 * group, which could be shorter than k but still must contain at least one character. Furthermore, there
 * must be a dash inserted between two groups, and you should convert all lowercase letters to uppercase.
 *
 * Return the reformatted license key.
 *
 * Example 1:
 *
 * Input: s = "5F3Z-2e-9-w", k = 4
 * Output: "5F3Z-2E9W"
 * Explanation: The string s has been split into two parts, each part has 4 characters.
 * Note that the two extra dashes are not needed and can be removed.
 *
 * Example 2:
 *
 * Input: s = "2-5g-3-J", k = 2
 * Output: "2-5G-3J"
 * Explanation: The string s has been split into three parts, each part has 2 characters except the first
 * part as it could be shorter as mentioned above.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of English letters, digits, and dashes '-'.
 *
 * - 1 <= k <= 10^4
 */
public class Solution0482_LicenseKeyFormatting_Approach2 {
    public String licenseKeyFormatting(String s, int k) {
        int totalChars = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '-') {
                totalChars++;
            }
        }
        int sizeOfFirstGroup = (totalChars % k);
        if (sizeOfFirstGroup == 0) {
            sizeOfFirstGroup = k;
        }
        StringBuilder ans = new StringBuilder();
        int i = 0;
        int count = 0;
        
        while (i < s.length()) {
            if (count == sizeOfFirstGroup) {
                count = 0;
                break;
            }
            if (s.charAt(i) != '-') {
                count++;
                ans.append(Character.toUpperCase(s.charAt(i)));
            }
            i++;
        }
        /* This case will only appear if the value of k is greater than or equal to the total number 
           of alphanumeric characters in string s */
        if (i >= s.length()) {
            return ans.toString();
        }
        ans.append('-');
        while (i < s.length()) {
            if (s.charAt(i) != '-') {
                /* Whenever the count is equal to k, we put a '-' after each group */
                if (count == k) {
                    ans.append('-');
                    count = 0;
                }
                ans.append(Character.toUpperCase(s.charAt(i)));
                count++;
            }
            i++;
        }
        return ans.toString();
    }
}
