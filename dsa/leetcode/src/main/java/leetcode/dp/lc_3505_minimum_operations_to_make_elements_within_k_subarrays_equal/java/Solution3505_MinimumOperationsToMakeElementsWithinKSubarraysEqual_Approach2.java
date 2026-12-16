package leetcode.dp.lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal.java;

// Problem: Minimum Operations to Make Elements Within K Subarrays Equal
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3505 - Minimum Operations to Make Elements Within K Subarrays Equal (Hard)
 *
 * You are given an integer array nums and two integers, x and k. You can perform the following operation
 * any number of times (including zero):
 *
 * - Increase or decrease any element of nums by 1.
 *
 * Return the minimum number of operations needed to have at least k non-overlapping subarrays of size
 * exactly x in nums, where all elements within each subarray are equal.
 *
 * Example 1:
 *
 * Input: nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2
 *
 * Output: 8
 *
 * Explanation:
 *
 * - Use 3 operations to add 3 to nums[1] and use 2 operations to subtract 2 from nums[3]. The resulting
 * array is [5, 1, 1, 1, 7, 3, 6, 4, -1].
 *
 * - Use 1 operation to add 1 to nums[5] and use 2 operations to subtract 2 from nums[6]. The resulting
 * array is [5, 1, 1, 1, 7, 4, 4, 4, -1].
 *
 * - Now, all elements within each subarray [1, 1, 1] (from indices 1 to 3) and [4, 4, 4] (from indices 5 to
 * 7) are equal. Since 8 total operations were used, 8 is the output.
 *
 * Example 2:
 *
 * Input: nums = [9,-2,-2,-2,1,5], x = 2, k = 2
 *
 * Output: 3
 *
 * Explanation:
 *
 * - Use 3 operations to subtract 3 from nums[4]. The resulting array is [9, -2, -2, -2, -2, 5].
 *
 * - Now, all elements within each subarray [-2, -2] (from indices 1 to 2) and [-2, -2] (from indices 3 to
 * 4) are equal. Since 3 operations were used, 3 is the output.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - -10^6 <= nums[i] <= 10^6
 *
 * - 2 <= x <= nums.length
 *
 * - 1 <= k <= 15
 *
 * - 2 <= k * x <= nums.length
 */
public class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2 {

    private static class MultiSet {

        TreeMap<Integer, Integer> counts = new TreeMap<>();
        int size = 0;
        long sum = 0;

        void add(int value) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            ++size;
            sum += value;
        }

        void remove(int value) {
            int count = counts.get(value);
            if (count == 1) {
                counts.remove(value);
            } else {
                counts.put(value, count - 1);
            }
            --size;
            sum -= value;
        }

        int min() {
            return counts.firstKey();
        }

        int max() {
            return counts.lastKey();
        }
    }

    private long[] getCosts(int[] nums, int x) {
        int n = nums.length;
        long[] ops = new long[n];
        MultiSet left = new MultiSet();
        MultiSet right = new MultiSet();

        for (int i = 0; i < n; ++i) {
            int value = nums[i];
            if (left.size == 0 || value <= left.max()) {
                left.add(value);
            } else {
                right.add(value);
            }
            if (i >= x) {
                value = nums[i - x];
                if (left.counts.containsKey(value)) {
                    left.remove(value);
                } else {
                    right.remove(value);
                }
            }
            if (left.size > right.size + 1) {
                value = left.max();
                left.remove(value);
                right.add(value);
            } else if (left.size < right.size) {
                value = right.min();
                right.remove(value);
                left.add(value);
            }
            if (i >= x - 1) {
                long mid = left.max();
                ops[i] =
                    mid * left.size - left.sum + right.sum - mid * right.size;
            }
        }
        return ops;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long[] ops = getCosts(nums, x);
        long[] pre = new long[n + 1];
        long[] cur = new long[n + 1];

        for (int j = 1; j <= k; ++j) {
            Arrays.fill(cur, Long.MAX_VALUE);
            for (int i = j * x; i <= n; ++i) {
                cur[i] = Math.min(cur[i - 1], pre[i - x] + ops[i - 1]);
            }
            long[] temp = pre;
            pre = cur;
            cur = temp;
        }
        return pre[n];
    }
}
