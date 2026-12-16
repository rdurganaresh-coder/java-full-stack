package leetcode.binary_search.lc_2555_maximize_win_from_two_segments.java;

// Problem: Maximize Win From Two Segments
// Approach 1/2: java solution || two pointer 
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
public class Solution2555_MaximizeWinFromTwoSegments_Approach1 {
    public int maximizeWin(int[] arr, int k) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for(int i = 1, j = 0; i<n; i++){
            while(arr[i]-arr[j] > k){
                j++;
            }
            left[i] = Math.max(left[i-1],(i-j+1));
        }

        right[n-1] = 1;
        for(int i = n-2, j = n-1; i>=0; i--){
            while(arr[j]- arr[i] > k){
                j--;
            }
            right[i] = Math.max(right[i+1],(j-i+1));
        } 

        int ans = 0;
        for(int i = 0; i<=n; i++){
            ans = Math.max(ans,((i == 0) ? 0 : left[i-1]) + ((i == n) ? 0 : right[i]));
        }
        return ans;
    }
}
