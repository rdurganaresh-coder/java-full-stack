package leetcode.stacks_queues.lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string.java;

// Problem: Using a Robot to Print the Lexicographically Smallest String
// Approach 3/3: I will give you idea, You Code || Most Easy Explanation + Dry Runs
// Source: https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2434 - Using a Robot to Print the Lexicographically Smallest String (Medium)
 *
 * You are given a string s and a robot that currently holds an empty string t. Apply one of the following
 * operations until s and t are both empty:
 *
 * - Remove the first character of a string s and give it to the robot. The robot will append this character
 * to the string t.
 *
 * - Remove the last character of a string t and give it to the robot. The robot will write this character
 * on paper.
 *
 * Return the lexicographically smallest string that can be written on the paper.
 *
 * Example 1:
 *
 * Input: s = "zza"
 * Output: "azz"
 * Explanation: Let p denote the written string.
 * Initially p="", s="zza", t="".
 * Perform first operation three times p="", s="", t="zza".
 * Perform second operation three times p="azz", s="", t="".
 *
 * Example 2:
 *
 * Input: s = "bac"
 * Output: "abc"
 * Explanation: Let p denote the written string.
 * Perform first operation twice p="", s="c", t="ba".
 * Perform second operation twice p="ab", s="c", t="".
 * Perform first operation p="ab", s="", t="c".
 * Perform second operation p="abc", s="", t="".
 *
 * Example 3:
 *
 * Input: s = "bdda"
 * Output: "addb"
 * Explanation: Let p denote the written string.
 * Initially p="", s="bdda", t="".
 * Perform first operation four times p="", s="", t="bdda".
 * Perform second operation four times p="addb", s="", t="".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only English lowercase letters.
 */
public class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach3 {
    public String robotWithString(String s) {
        StringBuilder ans = new StringBuilder();
        StringBuilder t = new StringBuilder();

        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        char sml = 'a';

        for (char c : s.toCharArray()) {
            if (c == sml) {
                ans.append(c);
            } else {
                t.append(c);
            }

            freq[c - 'a']--;
            while (sml <= 'z' && freq[sml - 'a'] == 0) {
                sml++;
            }

            while (t.length() > 0 && t.charAt(t.length() - 1) <= sml) {
                ans.append(t.charAt(t.length() - 1));
                t.setLength(t.length() - 1);
            }
        }

        while (t.length() > 0) {
            ans.append(t.charAt(t.length() - 1));
            t.setLength(t.length() - 1);
        }

        return ans.toString();
    }
}
