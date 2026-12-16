package leetcode.arrays.lc_3074_apple_redistribution_into_boxes.java;

// Problem: Apple Redistribution into Boxes
// Approach 2/3: B K's Solution (Without Sorting☠️ || 100% Beats🚀|| 2 Different Approaches🎯)
// Source: https://leetcode.com/problems/apple-redistribution-into-boxes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3074 - Apple Redistribution into Boxes (Easy)
 *
 * You are given an array apple of size n and an array capacity of size m.
 *
 * There are n packs where the i^th pack contains apple[i] apples. There are m boxes as well, and the i^th
 * box has a capacity of capacity[i] apples.
 *
 * Return the minimum number of boxes you need to select to redistribute these n packs of apples into boxes.
 *
 * Note that, apples from the same pack can be distributed into different boxes.
 *
 * Example 1:
 *
 * Input: apple = [1,3,2], capacity = [4,3,1,5,2]
 * Output: 2
 * Explanation: We will use boxes with capacities 4 and 5.
 * It is possible to distribute the apples as the total capacity is greater than or equal to the total
 * number of apples.
 *
 * Example 2:
 *
 * Input: apple = [5,5,5], capacity = [2,4,2,7]
 * Output: 4
 * Explanation: We will need to use all the boxes.
 *
 * Constraints:
 *
 * - 1 <= n == apple.length <= 50
 *
 * - 1 <= m == capacity.length <= 50
 *
 * - 1 <= apple[i], capacity[i] <= 50
 *
 * - The input is generated such that it's possible to redistribute packs of apples into boxes.
 */
public class Solution3074_AppleRedistributionIntoBoxes_Approach2 {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int[] hash = new int[51];
        int ans = 0, sum = 0;
        for(int i = 0; i < apple.length; i++) sum += apple[i];
        for(int i = 0; i < capacity.length; i++) hash[capacity[i]]++;
        for(int i = 50; i > 0; i--) {
            while(hash[i] > 0) {
                sum -= i;
                hash[i]--;
                ans++;
                if(sum <= 0) return ans;
            }
        }
        return ans;
    }
}
