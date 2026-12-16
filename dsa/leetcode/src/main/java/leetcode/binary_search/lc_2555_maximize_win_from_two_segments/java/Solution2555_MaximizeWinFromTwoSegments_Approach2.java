package leetcode.binary_search.lc_2555_maximize_win_from_two_segments.java;

// Problem: Maximize Win From Two Segments
// Approach 2/2: O(n) Sliding Window + Prefix Sum
// Source: https://leetcode.com/problems/maximize-win-from-two-segments/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2555 - Maximize Win From Two Segments (Medium)
 *
 * There are some prizes on the X-axis. You are given an integer array prizePositions that is sorted in non-
 * decreasing order, where prizePositions[i] is the position of the i^th prize. There could be different
 * prizes at the same position on the line. You are also given an integer k.
 *
 * You are allowed to select two segments with integer endpoints. The length of each segment must be k. You
 * will collect all prizes whose position falls within at least one of the two selected segments (including
 * the endpoints of the segments). The two selected segments may intersect.
 *
 * - For example if k = 2, you can choose segments [1, 3] and [2, 4], and you will win any prize i that
 * satisfies 1 <= prizePositions[i] <= 3 or 2 <= prizePositions[i] <= 4.
 *
 * Return the maximum number of prizes you can win if you choose the two segments optimally.
 *
 * Example 1:
 *
 * Input: prizePositions = [1,1,2,2,3,3,5], k = 2
 * Output: 7
 * Explanation: In this example, you can win all 7 prizes by selecting two segments [1, 3] and [3, 5].
 *
 * Example 2:
 *
 * Input: prizePositions = [1,2,3,4], k = 0
 * Output: 2
 * Explanation: For this example, one choice for the segments is [3, 3] and [4, 4], and you will be able to
 * get 2 prizes.
 *
 * Constraints:
 *
 * - 1 <= prizePositions.length <= 10^5
 *
 * - 1 <= prizePositions[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 *
 * - prizePositions is sorted in non-decreasing order.
 */
public class Solution2555_MaximizeWinFromTwoSegments_Approach2 {
    public int maximizeWin(int[] prizePositions, int k) {
        int n = prizePositions.length;

        // segments[i] is the right side index of the interval if the interval starts with index i
        // so segments[i] is non-decreasing
        // [i, segments[i]] is like [0, 3], [1, 3], [2, 5], [3, 6], [4, 9], [5, 9], ...
        int[] segments = new int[n];
        int r = 0;
        for (int i = 0; i < n; i++) {
            while (r < n && prizePositions[r] - prizePositions[i] <= k) {
                r++;
            }
            segments[i] = r - 1;
        }

        int[] suffixMax = new int[n + 1];
        suffixMax[n] = 0;
        for (int i = n - 1; i >= 0; i--) {
            suffixMax[i] = Math.max(suffixMax[i + 1], segments[i] - i + 1);
        }

        // if interval starting with index i is selected, select the max one from range [segments[i] + 1, n), pre computed in suffixMax
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, segments[i] - i + 1 + suffixMax[segments[i] + 1]);
        }
        return ans;
    }
}
