package leetcode.strings.lc_2839_check_if_strings_can_be_made_equal_with_operations_i.java;

// Problem: Check if Strings Can be Made Equal With Operations I
// Approach 2/3: 【Video】Even group and Odd group
// Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2839 - Check if Strings Can be Made Equal With Operations I (Easy)
 *
 * You are given two strings s1 and s2, both of length 4, consisting of lowercase English letters.
 *
 * You can apply the following operation on any of the two strings any number of times:
 *
 * - Choose any two indices i and j such that j - i = 2, then swap the two characters at those indices in
 * the string.
 *
 * Return true if you can make the strings s1 and s2 equal, and false otherwise.
 *
 * Example 1:
 *
 * Input: s1 = "abcd", s2 = "cdab"
 * Output: true
 * Explanation: We can do the following operations on s1:
 * - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbad".
 * - Choose the indices i = 1, j = 3. The resulting string is s1 = "cdab" = s2.
 *
 * Example 2:
 *
 * Input: s1 = "abcd", s2 = "dacb"
 * Output: false
 * Explanation: It is not possible to make the two strings equal.
 *
 * Constraints:
 *
 * - s1.length == s2.length == 4
 *
 * - s1 and s2 consist only of lowercase English letters.
 */
public class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2 {
    public boolean canBeEqual(String s1, String s2) {
        char[] even1 = new char[]{s1.charAt(0), s1.charAt(2)};
        char[] even2 = new char[]{s2.charAt(0), s2.charAt(2)};
        
        char[] odd1 = new char[]{s1.charAt(1), s1.charAt(3)};
        char[] odd2 = new char[]{s2.charAt(1), s2.charAt(3)};
        
        Arrays.sort(even1);
        Arrays.sort(even2);
        Arrays.sort(odd1);
        Arrays.sort(odd2);
        
        return Arrays.equals(even1, even2) &&
               Arrays.equals(odd1, odd2);        
    }
}
