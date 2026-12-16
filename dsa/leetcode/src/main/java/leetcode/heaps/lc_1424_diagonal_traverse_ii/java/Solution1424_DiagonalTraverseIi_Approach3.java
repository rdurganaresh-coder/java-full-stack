package leetcode.heaps.lc_1424_diagonal_traverse_ii.java;

// Problem: Diagonal Traverse II
// Approach 3/3: NeetCode Optimal Java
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
public class Solution1424_DiagonalTraverseIi_Approach3 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int n = 0;
        for(int i = nums.size()-1; i >= 0; i--){
            for(int j = 0; j < nums.get(i).size(); j++){
                n++;
                if(!map.containsKey(i+j)){
                    map.put(i+j, new ArrayList<>());
                }
                map.get(i+j).add(nums.get(i).get(j));
            }
        }
        int[] res = new int[n];
        int idx = 0;
        int curr = 0;
        while(map.containsKey(curr)){
            for(int num: map.get(curr)){
                res[idx] = num;
                idx++;
            }
            curr++;
        }
        return res;
    }
}
