package leetcode.strings.lc_2053_kth_distinct_string_in_an_array.java;

// Problem: Kth Distinct String in an Array
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/kth-distinct-string-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2053 - Kth Distinct String in an Array (Easy)
 *
 * A distinct string is a string that is present only once in an array.
 *
 * Given an array of strings arr, and an integer k, return the k^th distinct string present in arr. If there
 * are fewer than k distinct strings, return an empty string "".
 *
 * Note that the strings are considered in the order in which they appear in the array.
 *
 * Example 1:
 *
 * Input: arr = ["d","b","c","b","c","a"], k = 2
 * Output: "a"
 * Explanation:
 * The only distinct strings in arr are "d" and "a".
 * "d" appears 1^st, so it is the 1^st distinct string.
 * "a" appears 2^nd, so it is the 2^nd distinct string.
 * Since k == 2, "a" is returned.
 *
 * Example 2:
 *
 * Input: arr = ["aaa","aa","a"], k = 1
 * Output: "aaa"
 * Explanation:
 * All strings in arr are distinct, so the 1^st string "aaa" is returned.
 *
 * Example 3:
 *
 * Input: arr = ["a","b","a"], k = 3
 * Output: ""
 * Explanation:
 * The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".
 *
 * Constraints:
 *
 * - 1 <= k <= arr.length <= 1000
 *
 * - 1 <= arr[i].length <= 5
 *
 * - arr[i] consists of lowercase English letters.
 */
public class Solution2053_KthDistinctStringInAnArray_Approach1 {

    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        List<String> distinctStrings = new ArrayList<>();

        // Iterate through each string in the array
        for (int i = 0; i < n; i++) {
            String currentString = arr[i];
            boolean isDistinct = true;

            // Check if the current string is distinct
            for (int j = 0; j < n; j++) {
                if (j == i) continue; // Skip comparing with itself
                if (arr[j].equals(currentString)) {
                    isDistinct = false;
                    break;
                }
            }

            // If the string is distinct, add it to the list
            if (isDistinct) {
                distinctStrings.add(currentString);
            }
        }

        // Check if there are enough distinct strings
        if (distinctStrings.size() < k) {
            return "";
        }

        return distinctStrings.get(k - 1);
    }
}
