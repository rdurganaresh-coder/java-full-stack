package leetcode.arrays.lc_1733_minimum_number_of_people_to_teach.java;

// Problem: Minimum Number of People to Teach
// Approach 2/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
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
public class Solution1733_MinimumNumberOfPeopleToTeach_Approach2 {
    public int minimumTeachings(int totalLanguages, int[][] userLanguages, int[][] friendships) {
        Set<Integer> usersToTeach = new HashSet<>();
        
        // Step 1: Find users who cannot communicate
        for (int[] friendship : friendships) {
            int u1 = friendship[0] - 1;
            int u2 = friendship[1] - 1;
            boolean canCommunicate = false;
            
            for (int lang1 : userLanguages[u1]) {
                for (int lang2 : userLanguages[u2]) {
                    if (lang1 == lang2) {
                        canCommunicate = true;
                        break;
                    }
                }
                if (canCommunicate) break;
            }
            
            if (!canCommunicate) {
                usersToTeach.add(u1);
                usersToTeach.add(u2);
            }
        }
        
        int minUsersToTeach = userLanguages.length + 1;
        
        // Step 2: Try each language
        for (int lang = 1; lang <= totalLanguages; lang++) {
            int count = 0;
            
            for (int user : usersToTeach) {
                boolean knows = false;
                for (int l : userLanguages[user]) {
                    if (l == lang) {
                        knows = true;
                        break;
                    }
                }
                if (!knows) count++;
            }
            
            minUsersToTeach = Math.min(minUsersToTeach, count);
        }
        
        return minUsersToTeach;
    }
}
