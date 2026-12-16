package leetcode.dp.lc_1320_minimum_distance_to_type_a_word_using_two_fingers.java;

// Problem: Minimum Distance to Type a Word Using Two Fingers
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-distance-to-type-a-word-using-two-fingers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1320 - Minimum Distance to Type a Word Using Two Fingers (Hard)
 *
 * You have a keyboard layout as shown above in the X-Y plane, where each English uppercase letter is
 * located at some coordinate.
 *
 * - For example, the letter 'A' is located at coordinate (0, 0), the letter 'B' is located at coordinate
 * (0, 1), the letter 'P' is located at coordinate (2, 3) and the letter 'Z' is located at coordinate (4,
 * 1).
 *
 * Given the string word, return the minimum total distance to type such string using only two fingers.
 *
 * The distance between coordinates (x_1, y_1) and (x_2, y_2) is |x_1 - x_2| + |y_1 - y_2|.
 *
 * Note that the initial positions of your two fingers are considered free so do not count towards your
 * total distance, also your two fingers do not have to start at the first letter or the first two letters.
 *
 * Example 1:
 *
 * Input: word = "CAKE"
 * Output: 3
 * Explanation: Using two fingers, one optimal way to type "CAKE" is:
 * Finger 1 on letter 'C' -> cost = 0
 * Finger 1 on letter 'A' -> cost = Distance from letter 'C' to letter 'A' = 2
 * Finger 2 on letter 'K' -> cost = 0
 * Finger 2 on letter 'E' -> cost = Distance from letter 'K' to letter 'E' = 1
 * Total distance = 3
 *
 * Example 2:
 *
 * Input: word = "HAPPY"
 * Output: 6
 * Explanation: Using two fingers, one optimal way to type "HAPPY" is:
 * Finger 1 on letter 'H' -> cost = 0
 * Finger 1 on letter 'A' -> cost = Distance from letter 'H' to letter 'A' = 2
 * Finger 2 on letter 'P' -> cost = 0
 * Finger 2 on letter 'P' -> cost = Distance from letter 'P' to letter 'P' = 0
 * Finger 1 on letter 'Y' -> cost = Distance from letter 'A' to letter 'Y' = 4
 * Total distance = 6
 *
 * Constraints:
 *
 * - 2 <= word.length <= 300
 *
 * - word consists of uppercase English letters.
 */
public class Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1 {

    private int getDistance(int p, int q) {
        int x1 = p / 6;
        int y1 = p % 6;
        int x2 = q / 6;
        int y2 = q % 6;
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public int minimumDistance(String word) {
        int n = word.length();
        int[][][] dp = new int[n][26][26];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < 26; ++j) {
                for (int k = 0; k < 26; ++k) {
                    dp[i][j][k] = Integer.MAX_VALUE / 2;
                }
            }
        }

        for (int i = 0; i < 26; ++i) {
            dp[0][i][word.charAt(0) - 'A'] = 0;
            dp[0][word.charAt(0) - 'A'][i] = 0;
        }

        for (int i = 1; i < n; ++i) {
            int cur = word.charAt(i) - 'A';
            int prev = word.charAt(i - 1) - 'A';
            int d = getDistance(prev, cur);

            for (int j = 0; j < 26; ++j) {
                dp[i][cur][j] = Math.min(dp[i][cur][j], dp[i - 1][prev][j] + d);
                dp[i][j][cur] = Math.min(dp[i][j][cur], dp[i - 1][j][prev] + d);

                if (prev == j) {
                    for (int k = 0; k < 26; ++k) {
                        int d0 = getDistance(k, cur);
                        dp[i][cur][j] = Math.min(
                            dp[i][cur][j],
                            dp[i - 1][k][j] + d0
                        );
                        dp[i][j][cur] = Math.min(
                            dp[i][j][cur],
                            dp[i - 1][j][k] + d0
                        );
                    }
                }
            }
        }

        int ans = Integer.MAX_VALUE / 2;
        for (int i = 0; i < 26; ++i) {
            for (int j = 0; j < 26; ++j) {
                ans = Math.min(ans, dp[n - 1][i][j]);
            }
        }
        return ans;
    }
}
