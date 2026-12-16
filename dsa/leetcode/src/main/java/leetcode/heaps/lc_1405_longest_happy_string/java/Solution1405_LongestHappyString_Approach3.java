package leetcode.heaps.lc_1405_longest_happy_string.java;

// Problem: Longest Happy String
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/longest-happy-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1405 - Longest Happy String (Medium)
 *
 * A string s is called happy if it satisfies the following conditions:
 *
 * - s only contains the letters 'a', 'b', and 'c'.
 *
 * - s does not contain any of "aaa", "bbb", or "ccc" as a substring.
 *
 * - s contains at most a occurrences of the letter 'a'.
 *
 * - s contains at most b occurrences of the letter 'b'.
 *
 * - s contains at most c occurrences of the letter 'c'.
 *
 * Given three integers a, b, and c, return the longest possible happy string. If there are multiple longest
 * happy strings, return any of them. If there is no such string, return the empty string "".
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: a = 1, b = 1, c = 7
 * Output: "ccaccbcc"
 * Explanation: "ccbccacc" would also be a correct answer.
 *
 * Example 2:
 *
 * Input: a = 7, b = 1, c = 0
 * Output: "aabaa"
 * Explanation: It is the only correct answer in this case.
 *
 * Constraints:
 *
 * - 0 <= a, b, c <= 100
 *
 * - a + b + c > 0
 */
public class Solution1405_LongestHappyString_Approach3 {
    public String longestDiverseString(int a, int b, int c) {
        String res = "";
        PriorityQueue<Pair<Integer, Character>> maxHeap = new PriorityQueue<>(
                (i1, i2) -> i2.getKey() - i1.getKey());
        if (a > 0) {
            maxHeap.add(new Pair<>(a, 'a'));
        }
        if (b > 0) {
            maxHeap.add(new Pair<>(b, 'b'));
        }
        if (c > 0) {
            maxHeap.add(new Pair<>(c, 'c'));
        }

        while (!maxHeap.isEmpty()) {
            Pair<Integer, Character> item = maxHeap.poll();
            Integer count = item.getKey();
            Character ch = item.getValue();
            if (res.length() > 1
                    && ch.equals(res.charAt(res.length() - 1))
                    && ch.equals(res.charAt(res.length() - 2))) {
                if (maxHeap.isEmpty()) {
                    break;
                }
                Pair<Integer, Character> item2 = maxHeap.poll();
                Integer count2 = item2.getKey();
                Character ch2 = item2.getValue();
                res += ch2;
                count2 -= 1;
                if (count2 > 0) {
                    maxHeap.add(new Pair<>(count2, ch2));
                }
            } else {
                res += ch;
                count -= 1;
            }
            if (count > 0) {
                maxHeap.add(new Pair<>(count, ch));
            }
        }
        return res;
    }
}
