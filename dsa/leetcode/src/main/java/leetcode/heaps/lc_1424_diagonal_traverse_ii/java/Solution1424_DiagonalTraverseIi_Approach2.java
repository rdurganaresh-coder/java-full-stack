package leetcode.heaps.lc_1424_diagonal_traverse_ii.java;

// Problem: Diagonal Traverse II
// Approach 2/3: Official Editorial #2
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
public class Solution1424_DiagonalTraverseIi_Approach2 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Queue<Pair<Integer, Integer>> queue = new LinkedList();
        queue.offer(new Pair(0, 0));
        List<Integer> ans = new ArrayList();
        
        while (!queue.isEmpty()) {
            Pair<Integer, Integer> p = queue.poll();
            int row = p.getKey();
            int col = p.getValue();
            ans.add(nums.get(row).get(col));
            
            if (col == 0 && row + 1 < nums.size()) {
                queue.offer(new Pair(row + 1, col));
            }
            
            if (col + 1 < nums.get(row).size()) {
                queue.offer(new Pair(row, col + 1));
            }
        }
        
        // Java needs conversion
        int[] result = new int[ans.size()];
        int i = 0;
        for (int num : ans) {
            result[i] = num;
            i++;
        }
        
        return result;
    }
}
