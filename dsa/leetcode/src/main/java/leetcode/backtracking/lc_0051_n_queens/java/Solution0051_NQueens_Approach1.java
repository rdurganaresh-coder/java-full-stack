package leetcode.backtracking.lc_0051_n_queens.java;

// Problem: N-Queens
// Approach 1/2: 🛠🧭 General Approach for all Backtracking Questions
// Source: https://leetcode.com/problems/n-queens/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #51 - N-Queens (Hard)
 *
 * The n-queens puzzle is the problem of placing n queens on an n x n chessboard such that no two queens
 * attack each other.
 *
 * Given an integer n, return all distinct solutions to the n-queens puzzle. You may return the answer in
 * any order.
 *
 * Each solution contains a distinct board configuration of the n-queens' placement, where 'Q' and '.' both
 * indicate a queen and an empty space, respectively.
 *
 * Example 1:
 *
 * Input: n = 4
 * Output: [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
 * Explanation: There exist two distinct solutions to the 4-queens puzzle as shown above
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: [["Q"]]
 *
 * Constraints:
 *
 * - 1 <= n <= 9
 */
public class Solution0051_NQueens_Approach1 {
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
