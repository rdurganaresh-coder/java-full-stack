package leetcode.dp.lc_0042_trapping_rain_water.java;

// Problem: Trapping Rain Water
// Approach 1/3: 【Video】Keep max height on the both side.
// Source: https://leetcode.com/problems/trapping-rain-water/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #42 - Trapping Rain Water (Hard)
 *
 * Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how
 * much water it can trap after raining.
 *
 * Example 1:
 *
 * Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * Output: 6
 * Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1].
 * In this case, 6 units of rain water (blue section) are being trapped.
 *
 * Example 2:
 *
 * Input: height = [4,2,0,3,2,5]
 * Output: 9
 *
 * Constraints:
 *
 * - n == height.length
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - 0 <= height[i] <= 10^5
 */
public class Solution0042_TrappingRainWater_Approach1 {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];
        int water = 0;

        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            }
        }

        return water;        
    }
}
