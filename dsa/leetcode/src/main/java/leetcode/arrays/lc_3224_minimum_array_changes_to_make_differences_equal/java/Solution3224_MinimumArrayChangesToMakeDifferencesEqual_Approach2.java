package leetcode.arrays.lc_3224_minimum_array_changes_to_make_differences_equal.java;

// Problem: Minimum Array Changes to Make Differences Equal
// Approach 2/2: Just one pattern and boom the problem is done !!! Easiest solution 
// Source: https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3224 - Minimum Array Changes to Make Differences Equal (Medium)
 *
 * You are given an integer array nums of size n where n is even, and an integer k.
 *
 * You can perform some changes on the array, where in one change you can replace any element in the array
 * with any integer in the range from 0 to k.
 *
 * You need to perform some changes (possibly none) such that the final array satisfies the following condition:
 *
 * - There exists an integer X such that abs(a[i] - a[n - i - 1]) = X for all (0 <= i < n).
 *
 * Return the minimum number of changes required to satisfy the above condition.
 *
 * Example 1:
 *
 * Input: nums = [1,0,1,2,4,3], k = 4
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can perform the following changes:
 *
 * - Replace nums[1] by 2. The resulting array is nums = [1,2,1,2,4,3].
 *
 * - Replace nums[3] by 3. The resulting array is nums = [1,2,1,3,4,3].
 *
 * The integer X will be 2.
 *
 * Example 2:
 *
 * Input: nums = [0,1,2,3,3,6,5,4], k = 6
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can perform the following operations:
 *
 * - Replace nums[3] by 0. The resulting array is nums = [0,1,2,0,3,6,5,4].
 *
 * - Replace nums[4] by 4. The resulting array is nums = [0,1,2,0,4,6,5,4].
 *
 * The integer X will be 4.
 *
 * Constraints:
 *
 * - 2 <= n == nums.length <= 10^5
 *
 * - n is even.
 *
 * - 0 <= nums[i] <= k <= 10^5
 */
public class Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2 {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[k+1];
        int i = 0, j = n-1;
        HashMap<Integer,Integer> m = new HashMap<>();
        while(i<j){
            int x = Math.min(nums[i],nums[j]),
                y = Math.max(nums[i],nums[j]);
            i++;j--;
            m.put(y-x,m.getOrDefault(y-x,0)+1);
            int diff = Math.max(y,k-x);
            if(diff >= k) continue;
            
            ans[diff+1]++;
        }
        
        for(i=1;i<=k;i++)
            ans[i]+=ans[i-1];
        int res = n;
        
        for(i=0;i<ans.length;i++){
            res = Math.min(res, ans[i]*2 +
                + (n/2 - ans[i] - m.getOrDefault(i,0)));
        }
        return res;
    }
}
