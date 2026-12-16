package leetcode.dp.lc_0546_remove_boxes.java;

// Problem: Remove Boxes
// Approach 1/2: DP on Intervals + Count Carry (l, r, k) | Memoization | Explained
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
public class Solution0546_RemoveBoxes_Approach1 {
    public int removeBoxes(int[] boxes) {
        int n=boxes.length;
        int[][][] dp=new int[n][n][n];
        return remove(boxes,0,n-1,0,dp);
    }
    public int remove(int[] b, int left, int right, int streak, int[][][] dp){
        if(left>right)  return 0;
        if(dp[left][right][streak]!=0)  return dp[left][right][streak];

//1. Remove b[left] immediately along with k same-colored boxes Score = (k+1)^2 Then solve remaining [left+1 .. right] with fresh streak
        int max=remove(b,left+1,right,0,dp)+(streak+1)*(streak+1);

//2. Try to merge b[left] with a future same-colored box b[i] & Remove everything in between first so they become adjacent
        for(int i=left+1;i<=right;i++){
            if(b[left]==b[i]){
                int removeMiddle=remove(b,left+1,i-1,0,dp);//remove b/w left&i first
                int mergeLater   =remove(b,i,right,streak+1,dp); //now b[left] merges with b[i], streak increases
                max=Math.max(removeMiddle+mergeLater   ,max);
            }
        }
        return dp[left][right][streak]=max;
    }
}
