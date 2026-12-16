package leetcode.backtracking.lc_0216_combination_sum_iii.java;

// Problem: Combination Sum III
// Approach 2/2: Easy Backtracking Explanation 🎯 | Java ☕ | Recursion Approach🧠
// Source: https://leetcode.com/problems/combination-sum-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #216 - Combination Sum III (Medium)
 *
 * Find all valid combinations of k numbers that sum up to n such that the following conditions are true:
 *
 * - Only numbers 1 through 9 are used.
 *
 * - Each number is used at most once.
 *
 * Return a list of all possible valid combinations. The list must not contain the same combination twice,
 * and the combinations may be returned in any order.
 *
 * Example 1:
 *
 * Input: k = 3, n = 7
 * Output: [[1,2,4]]
 * Explanation:
 * 1 + 2 + 4 = 7
 * There are no other valid combinations.
 *
 * Example 2:
 *
 * Input: k = 3, n = 9
 * Output: [[1,2,6],[1,3,5],[2,3,4]]
 * Explanation:
 * 1 + 2 + 6 = 9
 * 1 + 3 + 5 = 9
 * 2 + 3 + 4 = 9
 * There are no other valid combinations.
 *
 * Example 3:
 *
 * Input: k = 4, n = 1
 * Output: []
 * Explanation: There are no valid combinations.
 * Using 4 different numbers in the range [1,9], the smallest sum we can get is 1+2+3+4 = 10 and since 10 >
 * 1, there are no valid combination.
 *
 * Constraints:
 *
 * - 2 <= k <= 9
 *
 * - 1 <= n <= 60
 */
public class Solution0216_CombinationSumIii_Approach2 {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> arr = new ArrayList<>();

        res(1, arr, new ArrayList<>(), k, n);

        return arr;
    }

    void res(int idx, List<List<Integer>> arr, List<Integer> chk, int k, int n){
        if(chk.size()==k){
            if(n==0){
                arr.add(new ArrayList<>(chk));
            }
            return;
        }

        for(int i=idx; i<10; i++){
            chk.add(i);
            res(i+1, arr, chk, k, n-i);
            chk.remove(chk.size()-1);
        }
    }
}
