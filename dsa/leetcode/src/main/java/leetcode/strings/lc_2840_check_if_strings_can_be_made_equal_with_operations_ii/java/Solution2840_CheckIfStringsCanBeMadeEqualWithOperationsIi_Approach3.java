package leetcode.strings.lc_2840_check_if_strings_can_be_made_equal_with_operations_ii.java;

// Problem: Check if Strings Can be Made Equal With Operations II
// Approach 3/3: All Approaches Explained | Brute Force → Optimal | Parity & Counting
// Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2840 - Check if Strings Can be Made Equal With Operations II (Medium)
 *
 * You are given two strings s1 and s2, both of length n, consisting of lowercase English letters.
 *
 * You can apply the following operation on any of the two strings any number of times:
 *
 * - Choose any two indices i and j such that i < j and the difference j - i is even, then swap the two
 * characters at those indices in the string.
 *
 * Return true if you can make the strings s1 and s2 equal, and false otherwise.
 *
 * Example 1:
 *
 * Input: s1 = "abcdba", s2 = "cabdab"
 * Output: true
 * Explanation: We can apply the following operations on s1:
 * - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbadba".
 * - Choose the indices i = 2, j = 4. The resulting string is s1 = "cbbdaa".
 * - Choose the indices i = 1, j = 5. The resulting string is s1 = "cabdab" = s2.
 *
 * Example 2:
 *
 * Input: s1 = "abe", s2 = "bea"
 * Output: false
 * Explanation: It is not possible to make the two strings equal.
 *
 * Constraints:
 *
 * - n == s1.length == s2.length
 *
 * - 1 <= n <= 10^5
 *
 * - s1 and s2 consist only of lowercase English letters.
 */
public class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach3 {
    public boolean checkStrings(String s1, String s2) {
        int n = s1.length();
        StringBuilder s1Even = new StringBuilder(), s1Odd = new StringBuilder();
        StringBuilder s2Even = new StringBuilder(), s2Odd = new StringBuilder();
        
        // Extract characters
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                s1Even.append(s1.charAt(i));
                s2Even.append(s2.charAt(i));
            } else {
                s1Odd.append(s1.charAt(i));
                s2Odd.append(s2.charAt(i));
            }
        }
        
        // Convert to arrays to sort
        char[] e1 = s1Even.toString().toCharArray();
        char[] e2 = s2Even.toString().toCharArray();
        char[] o1 = s1Odd.toString().toCharArray();
        char[] o2 = s2Odd.toString().toCharArray();
        
        Arrays.sort(e1); Arrays.sort(e2);
        Arrays.sort(o1); Arrays.sort(o2);
        
        return Arrays.equals(e1, e2) && Arrays.equals(o1, o2);
    }
}
