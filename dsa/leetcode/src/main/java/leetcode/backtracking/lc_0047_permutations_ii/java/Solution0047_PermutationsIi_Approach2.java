package leetcode.backtracking.lc_0047_permutations_ii.java;

// Problem: Permutations II
// Approach 2/3: 🛠🧭 General Approach for all Backtracking Questions
// Source: https://leetcode.com/problems/permutations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #47 - Permutations II (Medium)
 *
 * Given a collection of numbers, nums, that might contain duplicates, return all possible unique
 * permutations in any order.
 *
 * Example 1:
 *
 * Input: nums = [1,1,2]
 * Output:
 * [[1,1,2],
 *  [1,2,1],
 *  [2,1,1]]
 *
 * Example 2:
 *
 * Input: nums = [1,2,3]
 * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 8
 *
 * - -10 <= nums[i] <= 10
 */
public class Solution0047_PermutationsIi_Approach2 {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        generate(list,nums,0);
        return res;
    }
    public void generate(List<Integer> list,int[] nums,int index){
        if(index==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        generate(list,nums,index+1);
        list.remove(list.size()-1);
        generate(list,nums,index+1);
    }
}
