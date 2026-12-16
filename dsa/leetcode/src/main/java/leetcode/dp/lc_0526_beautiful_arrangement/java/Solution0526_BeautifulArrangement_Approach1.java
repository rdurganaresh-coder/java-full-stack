package leetcode.dp.lc_0526_beautiful_arrangement.java;

// Problem: Beautiful Arrangement
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/beautiful-arrangement/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #526 - Beautiful Arrangement (Medium)
 *
 * Suppose you have n integers labeled 1 through n. A permutation of those n integers perm (1-indexed) is
 * considered a beautiful arrangement if for every i (1 <= i <= n), either of the following is true:
 *
 * - perm[i] is divisible by i.
 *
 * - i is divisible by perm[i].
 *
 * Given an integer n, return the number of the beautiful arrangements that you can construct.
 *
 * Example 1:
 *
 * Input: n = 2
 * Output: 2
 * Explanation:
 * The first beautiful arrangement is [1,2]:
 *     - perm[1] = 1 is divisible by i = 1
 *     - perm[2] = 2 is divisible by i = 2
 * The second beautiful arrangement is [2,1]:
 *     - perm[1] = 2 is divisible by i = 1
 *     - i = 2 is divisible by perm[2] = 1
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n <= 15
 */
public class Solution0526_BeautifulArrangement_Approach1 {

    int count = 0;

    public int countArrangement(int N) {
        int[] nums = new int[N];
        for (int i = 1; i <= N; i++) nums[i - 1] = i;
        permute(nums, 0);
        return count;
    }

    public void permute(int[] nums, int l) {
        if (l == nums.length - 1) {
            int i;
            for (i = 1; i <= nums.length; i++) {
                if (nums[i - 1] % i != 0 && i % nums[i - 1] != 0) break;
            }
            if (i == nums.length + 1) {
                count++;
            }
        }
        for (int i = l; i < nums.length; i++) {
            swap(nums, i, l);
            permute(nums, l + 1);
            swap(nums, i, l);
        }
    }

    public void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
