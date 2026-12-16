package leetcode.dp.lc_0546_remove_boxes.java;

// Problem: Remove Boxes
// Approach 2/2: Interval Dp | Similar Problems
// Source: https://leetcode.com/problems/remove-boxes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #546 - Remove Boxes (Hard)
 *
 * You are given several boxes with different colors represented by different positive numbers.
 *
 * You may experience several rounds to remove boxes until there is no box left. Each time you can choose
 * some continuous boxes with the same color (i.e., composed of k boxes, k >= 1), remove them and get k * k
 * points.
 *
 * Return the maximum points you can get.
 *
 * Example 1:
 *
 * Input: boxes = [1,3,2,2,2,3,4,3,1]
 * Output: 23
 * Explanation:
 * [1, 3, 2, 2, 2, 3, 4, 3, 1]
 * ----> [1, 3, 3, 4, 3, 1] (3*3=9 points)
 * ----> [1, 3, 3, 3, 1] (1*1=1 points)
 * ----> [1, 1] (3*3=9 points)
 * ----> [] (2*2=4 points)
 *
 * Example 2:
 *
 * Input: boxes = [1,1,1]
 * Output: 9
 *
 * Example 3:
 *
 * Input: boxes = [1]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= boxes.length <= 100
 *
 * - 1 <= boxes[i] <= 100
 */
public class Solution0546_RemoveBoxes_Approach2 {
    int[] boxes;
    int[][][] dp;

    public int removeBoxes(int[] boxes) {
        this.boxes = boxes;
        int n = boxes.length;
        dp = new int[n][n][n];
        return solve(0, n - 1, 0);
    }

    private int solve(int l, int r, int k) {
        if (l > r) return 0;

        if (dp[l][r][k] != 0)
            return dp[l][r][k];

        int nl = l;
        int nk = k;

        while (nl + 1 <= r && boxes[nl] == boxes[nl + 1]) {
            nl++;
            nk++;
        }

        int ans = (nk + 1) * (nk + 1) + solve(nl + 1, r, 0);

        for (int i = nl + 1; i <= r; i++) {
            if (boxes[nl] == boxes[i] && boxes[i - 1] != boxes[i]) {
                ans = Math.max(
                    ans,
                    solve(nl + 1, i - 1, 0) + solve(i, r, nk + 1)
                );
            }
        }

        return dp[l][r][k] = ans;
    }
}
