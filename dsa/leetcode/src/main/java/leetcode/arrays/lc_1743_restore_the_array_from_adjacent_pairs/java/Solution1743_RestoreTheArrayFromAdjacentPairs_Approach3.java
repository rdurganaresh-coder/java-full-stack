package leetcode.arrays.lc_1743_restore_the_array_from_adjacent_pairs.java;

// Problem: Restore the Array From Adjacent Pairs
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1743 - Restore the Array From Adjacent Pairs (Medium)
 *
 * There is an integer array nums that consists of n unique elements, but you have forgotten it. However,
 * you do remember every pair of adjacent elements in nums.
 *
 * You are given a 2D integer array adjacentPairs of size n - 1 where each adjacentPairs[i] = [u_i, v_i]
 * indicates that the elements u_i and v_i are adjacent in nums.
 *
 * It is guaranteed that every adjacent pair of elements nums[i] and nums[i+1] will exist in adjacentPairs,
 * either as [nums[i], nums[i+1]] or [nums[i+1], nums[i]]. The pairs can appear in any order.
 *
 * Return the original array nums. If there are multiple solutions, return any of them.
 *
 * Example 1:
 *
 * Input: adjacentPairs = [[2,1],[3,4],[3,2]]
 * Output: [1,2,3,4]
 * Explanation: This array has all its adjacent pairs in adjacentPairs.
 * Notice that adjacentPairs[i] may not be in left-to-right order.
 *
 * Example 2:
 *
 * Input: adjacentPairs = [[4,-2],[1,4],[-3,1]]
 * Output: [-2,4,1,-3]
 * Explanation: There can be negative numbers.
 * Another solution is [-3,1,4,-2], which would also be accepted.
 *
 * Example 3:
 *
 * Input: adjacentPairs = [[100000,-100000]]
 * Output: [100000,-100000]
 *
 * Constraints:
 *
 * - nums.length == n
 *
 * - adjacentPairs.length == n - 1
 *
 * - adjacentPairs[i].length == 2
 *
 * - 2 <= n <= 10^5
 *
 * - -10^5 <= nums[i], u_i, v_i <= 10^5
 *
 * - There exists some nums that has adjacentPairs as its pairs.
 */
public class Solution1743_RestoreTheArrayFromAdjacentPairs_Approach3 {
    public static int[] restoreArray(int[][] adjacentPairs) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for(int[] p: adjacentPairs){
            int a = p[0], b = p[1];
            g.computeIfAbsent(a,val -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b,val -> new ArrayList<>()).add(a);
        }
        int source = 0;
        for(int node: g.keySet()){
            if(g.get(node).size() == 1){
                source = node;
                break;
            }
        }
        int[] res = new int[adjacentPairs.length+1];
        Set<Integer> visited = new HashSet<>();
        dfs(g, source, res, visited, 0);
        return res;
    }
    private static void dfs(Map<Integer, List<Integer>> g, int node, int[] res, Set<Integer> visited, int i){
        res[i++] = node;
        visited.add(node);
        
        for(int ne: g.get(node)){
            if(!visited.contains(ne))
                dfs(g, ne, res, visited, i);
        }
    }
}
