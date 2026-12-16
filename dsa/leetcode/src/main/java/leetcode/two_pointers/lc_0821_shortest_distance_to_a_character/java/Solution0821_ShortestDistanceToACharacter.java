package leetcode.two_pointers.lc_0821_shortest_distance_to_a_character.java;

// Problem: Shortest Distance to a Character
// Approach 1/1: 😼 Monotonic Stack & Optimized Non-Stack (1 Pass vs 2 Pass)
// Source: https://leetcode.com/problems/shortest-distance-to-a-character/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #821 - Shortest Distance to a Character (Easy)
 *
 * Given a string s and a character c that occurs in s, return an array of integers answer where
 * answer.length == s.length and answer[i] is the distance from index i to the closest occurrence of
 * character c in s.
 *
 * The distance between two indices i and j is abs(i - j), where abs is the absolute value function.
 *
 * Example 1:
 *
 * Input: s = "loveleetcode", c = "e"
 * Output: [3,2,1,0,1,0,0,1,2,2,1,0]
 * Explanation: The character 'e' appears at indices 3, 5, 6, and 11 (0-indexed).
 * The closest occurrence of 'e' for index 0 is at index 3, so the distance is abs(0 - 3) = 3.
 * The closest occurrence of 'e' for index 1 is at index 3, so the distance is abs(1 - 3) = 2.
 * For index 4, there is a tie between the 'e' at index 3 and the 'e' at index 5, but the distance is still
 * the same: abs(4 - 3) == abs(4 - 5) = 1.
 * The closest occurrence of 'e' for index 8 is at index 6, so the distance is abs(8 - 6) = 2.
 *
 * Example 2:
 *
 * Input: s = "aaab", c = "b"
 * Output: [3,2,1,0]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s[i] and c are lowercase English letters.
 *
 * - It is guaranteed that c occurs at least once in s.
 */
public class Solution0821_ShortestDistanceToACharacter {
    public int[] shortestToChar(String s, char c) {
        int lastC = -s.length()-1;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[s.length()];
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != c) {
                st.push(i);
                continue;
            }
            while(!st.isEmpty()) {
                int idx = st.pop();
                ans[idx] = Math.min(idx-lastC, i-idx);
            }
            lastC = i;
        }
        while(!st.isEmpty()) {
            int idx = st.pop();
            ans[idx] = idx-lastC;
        }
        return ans;
    }
}
