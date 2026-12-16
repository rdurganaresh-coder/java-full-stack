package leetcode.dp.lc_3469_find_minimum_cost_to_remove_array_elements.java;

// Problem: Find Minimum Cost to Remove Array Elements
// Approach 2/3: ⭐️Simple  DP Solution ✅ with Explanantion || Recursive DP || Cpp | Java | Python
// Source: https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3469 - Find Minimum Cost to Remove Array Elements (Medium)
 *
 * You are given an integer array nums. Your task is to remove all elements from the array by performing one
 * of the following operations at each step until nums is empty:
 *
 * - Choose any two elements from the first three elements of nums and remove them. The cost of this
 * operation is the maximum of the two elements removed.
 *
 * - If fewer than three elements remain in nums, remove all the remaining elements in a single operation.
 * The cost of this operation is the maximum of the remaining elements.
 *
 * Return the minimum cost required to remove all the elements.
 *
 * Example 1:
 *
 * Input: nums = [6,2,8,4]
 *
 * Output: 12
 *
 * Explanation:
 *
 * Initially, nums = [6, 2, 8, 4].
 *
 * - In the first operation, remove nums[0] = 6 and nums[2] = 8 with a cost of max(6, 8) = 8. Now, nums = [2, 4].
 *
 * - In the second operation, remove the remaining elements with a cost of max(2, 4) = 4.
 *
 * The cost to remove all elements is 8 + 4 = 12. This is the minimum cost to remove all elements in nums.
 * Hence, the output is 12.
 *
 * Example 2:
 *
 * Input: nums = [2,1,3,3]
 *
 * Output: 5
 *
 * Explanation:
 *
 * Initially, nums = [2, 1, 3, 3].
 *
 * - In the first operation, remove nums[0] = 2 and nums[1] = 1 with a cost of max(2, 1) = 2. Now, nums = [3, 3].
 *
 * - In the second operation remove the remaining elements with a cost of max(3, 3) = 3.
 *
 * The cost to remove all elements is 2 + 3 = 5. This is the minimum cost to remove all elements in nums.
 * Hence, the output is 5.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 10^6
 */
public class Solution3469_FindMinimumCostToRemoveArrayElements_Approach2 {
    List<List<Long>> dp;

    long sol(int[] nums, long i, long p) {
        long n = nums.length;
        if (i >= n) {
            if (p < n && p >= 0)
                return nums[(int) p];
            return 0;
        }
        if (i == n - 1) {
            long maxi = nums[(int) i];
            if (p < n && p >= 0)
                maxi = Math.max(maxi, nums[(int) p]);
            return maxi;
        }
        if (dp.get((int) i).get((int) p) != -1)
            return dp.get((int) i).get((int) p);
        long ans = (long) 1e11;
        long j = i + 1;
        ans = Math.min(ans, Math.max(nums[(int) p], nums[(int) i]) + sol(nums, i + 2, i + 1));
        ans = Math.min(ans, Math.max(nums[(int) p], nums[(int) (i + 1)]) + sol(nums, i + 2, i));
        ans = Math.min(ans, Math.max(nums[(int) i], nums[(int) (i + 1)]) + sol(nums, i + 2, p));
        dp.get((int) i).set((int) p, ans);
        return ans;
    }

    public int minCost(int[] nums) {
        int n = nums.length;
        if (n < 3) {
            if (n == 1)
                return nums[n - 1];
            return Math.max(nums[0], nums[1]);
        }
        dp = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            List<Long> temp = new ArrayList<>(Collections.nCopies(n + 1, -1L));
            dp.add(temp);
        }
        long ans = (long) 1e11;
        ans = sol(nums, 1, 0);
        return (int) ans;
    }
}
