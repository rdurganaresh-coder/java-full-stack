package leetcode.strings.lc_0434_number_of_segments_in_a_string.java;

// Problem: Number of Segments in a String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-segments-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #434 - Number of Segments in a String (Easy)
 *
 * Given a string s, return the number of segments in the string.
 *
 * A segment is defined to be a contiguous sequence of non-space characters.
 *
 * Example 1:
 *
 * Input: s = "Hello, my name is John"
 * Output: 5
 * Explanation: The five segments are ["Hello,", "my", "name", "is", "John"]
 *
 * Example 2:
 *
 * Input: s = "Hello"
 * Output: 1
 *
 * Constraints:
 *
 * - 0 <= s.length <= 300
 *
 * - s consists of lowercase and uppercase English letters, digits, or one of the following characters
 * "!@#$%^&*()_+-=',.:".
 *
 * - The only space character in s is ' '.
 */
public class Solution0434_NumberOfSegmentsInAString_Approach2 {
    public int countSegments(String s) {
        int segmentCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if ((i == 0 || s.charAt(i-1) == ' ') && s.charAt(i) != ' ') {
                segmentCount++;
            }
        }

        return segmentCount;
    }
}
