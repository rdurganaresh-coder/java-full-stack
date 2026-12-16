package leetcode.two_pointers.lc_1750_minimum_length_of_string_after_deleting_similar_ends.java;

// Problem: Minimum Length of String After Deleting Similar Ends
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1750 - Minimum Length of String After Deleting Similar Ends (Medium)
 *
 * Given a string s consisting only of characters 'a', 'b', and 'c'. You are asked to apply the following
 * algorithm on the string any number of times:
 *
 * - Pick a non-empty prefix from the string s where all the characters in the prefix are equal.
 *
 * - Pick a non-empty suffix from the string s where all the characters in this suffix are equal.
 *
 * - The prefix and the suffix should not intersect at any index.
 *
 * - The characters from the prefix and suffix must be the same.
 *
 * - Delete both the prefix and the suffix.
 *
 * Return the minimum length of s after performing the above operation any number of times (possibly zero times).
 *
 * Example 1:
 *
 * Input: s = "ca"
 * Output: 2
 * Explanation: You can't remove any characters, so the string stays as is.
 *
 * Example 2:
 *
 * Input: s = "cabaabac"
 * Output: 0
 * Explanation: An optimal sequence of operations is:
 * - Take prefix = "c" and suffix = "c" and remove them, s = "abaaba".
 * - Take prefix = "a" and suffix = "a" and remove them, s = "baab".
 * - Take prefix = "b" and suffix = "b" and remove them, s = "aa".
 * - Take prefix = "a" and suffix = "a" and remove them, s = "".
 *
 * Example 3:
 *
 * Input: s = "aabccabba"
 * Output: 3
 * Explanation: An optimal sequence of operations is:
 * - Take prefix = "aa" and suffix = "a" and remove them, s = "bccabb".
 * - Take prefix = "b" and suffix = "bb" and remove them, s = "cca".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s only consists of characters 'a', 'b', and 'c'.
 */
public class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2 {
    public int minimumLength(String s) {
        return deleteSimilarEnds(s, 0, s.length() - 1);
    }

    // Deletes similar ends and returns remaining length
    private int deleteSimilarEnds(String s, int begin, int end) {
        // The ends differ or meet in the middle
        if (begin >= end || s.charAt(begin) != s.charAt(end)) {
            return end - begin + 1;
        } else {
            char c = s.charAt(begin);

            // Delete consecutive occurrences of c from prefix
            while (begin <= end && s.charAt(begin) == c) {
                begin++;
            }

            // Delete consecutive occurrences of c from suffix
            while (end > begin && s.charAt(end) == c) {
                end--;
            }

            return deleteSimilarEnds(s, begin, end);
        }
    }
}
