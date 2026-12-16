package leetcode.arrays.lc_1733_minimum_number_of_people_to_teach.java;

// Problem: Minimum Number of People to Teach
// Approach 3/3: 100% Working Code (Java/Go/C/C++/Python3)
// Source: https://leetcode.com/problems/minimum-number-of-people-to-teach/

import java.util.*;
/**
 * [PROBLEM STATEMENT]
 * #1733 - Minimum Number of People to Teach (Medium)
 *
 * On a social network consisting of m users and some friendships between users, two users can communicate
 * with each other if they know a common language.
 *
 * You are given an integer n, an array languages, and an array friendships where:
 *
 * - There are n languages numbered 1 through n,
 *
 * - languages[i] is the set of languages the i^th user knows, and
 *
 * - friendships[i] = [u_i, v_i] denotes a friendship between the users u^_i and v_i.
 *
 * You can choose one language and teach it to some users so that all friends can communicate with each
 * other. Return the minimum number of users you need to teach.
 *
 * Note that friendships are not transitive, meaning if x is a friend of y and y is a friend of z, this
 * doesn't guarantee that x is a friend of z.
 *
 * Example 1:
 *
 * Input: n = 2, languages = [[1],[2],[1,2]], friendships = [[1,2],[1,3],[2,3]]
 * Output: 1
 * Explanation: You can either teach user 1 the second language or user 2 the first language.
 *
 * Example 2:
 *
 * Input: n = 3, languages = [[2],[1,3],[1,2],[3]], friendships = [[1,4],[1,2],[3,4],[2,3]]
 * Output: 2
 * Explanation: Teach the third language to users 1 and 3, yielding two users to teach.
 *
 * Constraints:
 *
 * - 2 <= n <= 500
 *
 * - languages.length == m
 *
 * - 1 <= m <= 500
 *
 * - 1 <= languages[i].length <= n
 *
 * - 1 <= languages[i][j] <= n
 *
 * - 1 <= u_i < v_i <= languages.length
 *
 * - 1 <= friendships.length <= 500
 *
 * - All tuples (u_i, v_i) are unique
 *
 * - languages[i] contains only unique values
 */
public class Solution1733_MinimumNumberOfPeopleToTeach_Approach3 {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        Set<Integer> need = new HashSet<>();
        
        for (int[] p : friendships) {
            int u = p[0] - 1, v = p[1] - 1;
            boolean ok = false;
            for (int x : languages[u]) {
                for (int y : languages[v]) {
                    if (x == y) {
                        ok = true;
                        break;
                    }
                }
                if (ok) break;
            }
            if (!ok) {
                need.add(u);
                need.add(v);
            }
        }
        
        int ans = languages.length + 1;
        for (int i = 1; i <= n; ++i) {
            int cans = 0;
            for (int v : need) {
                boolean found = false;
                for (int c : languages[v]) {
                    if (c == i) {
                        found = true;
                        break;
                    }
                }
                if (!found) cans++;
            }
            ans = Math.min(ans, cans);
        }
        return ans;
    }
}
