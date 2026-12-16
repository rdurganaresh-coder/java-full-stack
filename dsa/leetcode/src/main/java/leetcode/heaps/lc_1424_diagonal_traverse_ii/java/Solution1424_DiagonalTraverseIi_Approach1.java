package leetcode.heaps.lc_1424_diagonal_traverse_ii.java;

// Problem: Diagonal Traverse II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/diagonal-traverse-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1424 - Diagonal Traverse II (Medium)
 *
 * Given a 2D integer array nums, return all elements of nums in diagonal order as shown in the below images.
 *
 * Example 1:
 *
 * Input: nums = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [1,4,2,7,5,3,8,6,9]
 *
 * Example 2:
 *
 * Input: nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]
 * Output: [1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i].length <= 10^5
 *
 * - 1 <= sum(nums[i].length) <= 10^5
 *
 * - 1 <= nums[i][j] <= 10^5
 */
public class Solution1424_DiagonalTraverseIi_Approach1 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Map<Integer, List<Integer>> groups = new HashMap();
        int n = 0;
        for (int row = nums.size() - 1; row >= 0; row--) {
            for (int col = 0; col < nums.get(row).size(); col++) {
                int diagonal = row + col;
                if (!groups.containsKey(diagonal)) {
                    groups.put(diagonal, new ArrayList<Integer>());
                }
                
                groups.get(diagonal).add(nums.get(row).get(col));
                n++;
            }
        }
        
        int[] ans = new int[n];
        int i = 0;
        int curr = 0;
        
        while (groups.containsKey(curr)) {
            for (int num : groups.get(curr)) {
                ans[i] = num;
                i++;
            }
            
            curr++;
        }
        
        return ans;
    }
}
