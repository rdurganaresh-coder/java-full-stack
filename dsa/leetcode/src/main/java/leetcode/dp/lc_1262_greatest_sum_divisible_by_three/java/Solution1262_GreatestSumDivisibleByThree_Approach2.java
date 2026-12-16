package leetcode.dp.lc_1262_greatest_sum_divisible_by_three.java;

// Problem: Greatest Sum Divisible by Three
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/greatest-sum-divisible-by-three/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1262 - Greatest Sum Divisible by Three (Medium)
 *
 * Given an integer array nums, return the maximum possible sum of elements of the array such that it is
 * divisible by three.
 *
 * Example 1:
 *
 * Input: nums = [3,6,5,1,8]
 * Output: 18
 * Explanation: Pick numbers 3, 6, 1 and 8 their sum is 18 (maximum sum divisible by 3).
 *
 * Example 2:
 *
 * Input: nums = [4]
 * Output: 0
 * Explanation: Since 4 is not divisible by 3, do not pick any number.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,4]
 * Output: 12
 * Explanation: Pick numbers 1, 3, 4 and 4 their sum is 12 (maximum sum divisible by 3).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 4 * 10^4
 *
 * - 1 <= nums[i] <= 10^4
 */
public class Solution1262_GreatestSumDivisibleByThree_Approach2 {

    public int maxSumDivThree(int[] nums) {
        // Use v[0], v[1], v[2] to represent a, b, c respectively.
        List<Integer>[] v = new List[3];
        for (int i = 0; i < 3; ++i) {
            v[i] = new ArrayList<Integer>();
        }
        for (int num : nums) {
            v[num % 3].add(num);
        }
        Collections.sort(v[1], (a, b) -> b - a);
        Collections.sort(v[2], (a, b) -> b - a);

        int tot = Arrays.stream(nums).sum();
        int remove = Integer.MAX_VALUE;

        if (tot % 3 == 0) {
            remove = 0;
        } else if (tot % 3 == 1) {
            if (v[1].size() >= 1) {
                remove = Math.min(remove, v[1].get(v[1].size() - 1));
            }
            if (v[2].size() >= 2) {
                remove = Math.min(
                    remove,
                    v[2].get(v[2].size() - 2) + v[2].get(v[2].size() - 1)
                );
            }
        } else {
            if (v[1].size() >= 2) {
                remove = Math.min(
                    remove,
                    v[1].get(v[1].size() - 2) + v[1].get(v[1].size() - 1)
                );
            }
            if (v[2].size() >= 1) {
                remove = Math.min(remove, v[2].get(v[2].size() - 1));
            }
        }

        return tot - remove;
    }
}
