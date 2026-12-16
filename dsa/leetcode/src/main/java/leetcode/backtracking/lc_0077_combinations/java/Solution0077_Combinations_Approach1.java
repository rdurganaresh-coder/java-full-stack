package leetcode.backtracking.lc_0077_combinations.java;

// Problem: Combinations
// Approach 1/2: [Backtracking🔥] | Most Easy to Understand Solution🚀 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/combinations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #77 - Combinations (Medium)
 *
 * Given two integers n and k, return all possible combinations of k numbers chosen from the range [1, n].
 *
 * You may return the answer in any order.
 *
 * Example 1:
 *
 * Input: n = 4, k = 2
 * Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
 * Explanation: There are 4 choose 2 = 6 total combinations.
 * Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.
 *
 * Example 2:
 *
 * Input: n = 1, k = 1
 * Output: [[1]]
 * Explanation: There is 1 choose 1 = 1 total combination.
 *
 * Constraints:
 *
 * - 1 <= n <= 20
 *
 * - 1 <= k <= n
 */
public class Solution0077_Combinations_Approach1 {
    List<List<Integer>> ans = new ArrayList<>();
    
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> list = new ArrayList<>();
        helper(n, k, 0, list);
        return ans;
    }

    void helper(int n, int k, int num, List<Integer> list) {
        if (k == 0) {
            // If we've picked k numbers, add the combination to answer
            ans.add(new ArrayList<>(list));
            return;
        }
        
        for (int i = num + 1; i <= n; i++) {
            list.add(i);                       // Choose the number
            helper(n, k - 1, i, list);         // Explore further
            list.remove(list.size() - 1);      // Backtrack
        }
    }
}
