package leetcode.dp.lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal.java;

// Problem: Maximum Product of Subsequences With an Alternating Sum Equal to K
// Approach 3/3: DP with Memoization || Java || Easiest Ever || Map ✅
// Source: https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3509 - Maximum Product of Subsequences With an Alternating Sum Equal to K (Hard)
 *
 * You are given an integer array nums and two integers, k and limit. Your task is to find a non-empty
 * subsequence of nums that:
 *
 * - Has an alternating sum equal to k.
 *
 * - Maximizes the product of all its numbers without the product exceeding limit.
 *
 * Return the product of the numbers in such a subsequence. If no subsequence satisfies the requirements,
 * return -1.
 *
 * The alternating sum of a 0-indexed array is defined as the sum of the elements at even indices minus the
 * sum of the elements at odd indices.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], k = 2, limit = 10
 *
 * Output: 6
 *
 * Explanation:
 *
 * The subsequences with an alternating sum of 2 are:
 *
 * - [1, 2, 3]
 *
 * - Alternating Sum: 1 - 2 + 3 = 2
 *
 * - Product: 1 * 2 * 3 = 6
 *
 * - [2]
 *
 * - Alternating Sum: 2
 *
 * - Product: 2
 *
 * The maximum product within the limit is 6.
 *
 * Example 2:
 *
 * Input: nums = [0,2,3], k = -5, limit = 12
 *
 * Output: -1
 *
 * Explanation:
 *
 * A subsequence with an alternating sum of exactly -5 does not exist.
 *
 * Example 3:
 *
 * Input: nums = [2,2,3,3], k = 0, limit = 9
 *
 * Output: 9
 *
 * Explanation:
 *
 * The subsequences with an alternating sum of 0 are:
 *
 * - [2, 2]
 *
 * - Alternating Sum: 2 - 2 = 0
 *
 * - Product: 2 * 2 = 4
 *
 * - [3, 3]
 *
 * - Alternating Sum: 3 - 3 = 0
 *
 * - Product: 3 * 3 = 9
 *
 * - [2, 2, 3, 3]
 *
 * - Alternating Sum: 2 - 2 + 3 - 3 = 0
 *
 * - Product: 2 * 2 * 3 * 3 = 36
 *
 * The subsequence [2, 2, 3, 3] has the greatest product with an alternating sum equal to k, but 36 > 9. The
 * next greatest product is 9, which is within the limit.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 150
 *
 * - 0 <= nums[i] <= 12
 *
 * - -10^5 <= k <= 10^5
 *
 * - 1 <= limit <= 5000
 */
public class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3 {
    public int maxProduct(int[] nums, int k, int limit) {
        // int[][][] dp = new int[nums.length][2][k+1
        HashMap<List<Integer>, Integer> dp = new HashMap<>();
        int sum=0;
        for(int i:nums) sum += i;
        sum = Math.min(900, sum);
        if(k<-sum || k>sum) return -1;
        return helper(nums, 0, 0, limit, 1, k, dp);
    }

    public int helper(int[] nums, int i, int turn, int limit, int product, int k, HashMap<List<Integer>, Integer> dp){
        if(i==nums.length && k==0 && product<=limit && turn!=0) return product;
        
        if(i==nums.length) return -1;
        if(product>limit) product=limit+1;
        // int[] temp = new int[]{i, turn, product, k};
        // String temp = i+""+turn+""+product+""+k;
        List<Integer> temp = new ArrayList<>();
        temp.add(i);
        temp.add(turn);
        temp.add(product);
        temp.add(k);
        if(dp.containsKey(temp)) {
            // System.out.println("hello");
            return dp.get(temp);
        }
        int ans=-1;
        ans = Math.max(ans, helper(nums, i+1, turn, limit , product, k,dp));
        ans = Math.max(ans, helper(nums, i+1,(turn==2?1:2), limit, product*nums[i], k-(turn==2?-nums[i]:nums[i]),dp));
        dp.put(temp, ans);
        return ans;
        
    }
}
