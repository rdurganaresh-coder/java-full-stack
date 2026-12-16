package leetcode.stacks_queues.lc_3542_minimum_operations_to_convert_all_elements_to_zero.java;

// Problem: Minimum Operations to Convert All Elements to Zero
// Approach 2/3: Monotonic Stack | Beats 100%
// Source: https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3542 - Minimum Operations to Convert All Elements to Zero (Medium)
 *
 * You are given an array nums of size n, consisting of non-negative integers. Your task is to apply some
 * (possibly zero) operations on the array so that all elements become 0.
 *
 * In one operation, you can select a subarray [i, j] (where 0 <= i <= j < n) and set all occurrences of the
 * minimum non-negative integer in that subarray to 0.
 *
 * Return the minimum number of operations required to make all elements in the array 0.
 *
 * Example 1:
 *
 * Input: nums = [0,2]
 *
 * Output: 1
 *
 * Explanation:
 *
 * - Select the subarray [1,1] (which is [2]), where the minimum non-negative integer is 2. Setting all
 * occurrences of 2 to 0 results in [0,0].
 *
 * - Thus, the minimum number of operations required is 1.
 *
 * Example 2:
 *
 * Input: nums = [3,1,2,1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * - Select subarray [1,3] (which is [1,2,1]), where the minimum non-negative integer is 1. Setting all
 * occurrences of 1 to 0 results in [3,0,2,0].
 *
 * - Select subarray [2,2] (which is [2]), where the minimum non-negative integer is 2. Setting all
 * occurrences of 2 to 0 results in [3,0,0,0].
 *
 * - Select subarray [0,0] (which is [3]), where the minimum non-negative integer is 3. Setting all
 * occurrences of 3 to 0 results in [0,0,0,0].
 *
 * - Thus, the minimum number of operations required is 3.
 *
 * Example 3:
 *
 * Input: nums = [1,2,1,2,1,2]
 *
 * Output: 4
 *
 * Explanation:
 *
 * - Select subarray [0,5] (which is [1,2,1,2,1,2]), where the minimum non-negative integer is 1. Setting
 * all occurrences of 1 to 0 results in [0,2,0,2,0,2].
 *
 * - Select subarray [1,1] (which is [2]), where the minimum non-negative integer is 2. Setting all
 * occurrences of 2 to 0 results in [0,0,0,2,0,2].
 *
 * - Select subarray [3,3] (which is [2]), where the minimum non-negative integer is 2. Setting all
 * occurrences of 2 to 0 results in [0,0,0,0,0,2].
 *
 * - Select subarray [5,5] (which is [2]), where the minimum non-negative integer is 2. Setting all
 * occurrences of 2 to 0 results in [0,0,0,0,0,0].
 *
 * - Thus, the minimum number of operations required is 4.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^5
 */
public class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2 {
    private void groupIdx(List<List<Integer>> groups, int[] vals) {
        int pos = 0;
        int n = vals.length;
        while (pos < n) {
            if (vals[pos] > 0) {
                groups.get(vals[pos]).add(pos);
            }
            pos++;
        }
    }

    private int countOperations(List<Integer> positions, FenwickTree tracker) {
        int ops = 0;
        int lastPos = -2;
        int it = 0;
        int m = positions.size();
        while (it < m) {
            int curr = positions.get(it);
            if (lastPos == -2 || tracker.rangeCount(lastPos + 1, curr - 1) > 0) {
                ops++;
            }
            lastPos = curr;
            it++;
        }
        int j = 0;
        while (j < m) {
            tracker.mark(positions.get(j), 1);
            j++;
        }
        return ops;
    }

    public int minOperations(int[] nums) {
        int n = nums.length;
        int peak = 0, idx = 0;
        while (idx < n) {
            if (nums[idx] > peak) {
                peak = nums[idx];
            }
            idx++;
        }

        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i <= peak + 5; i++) {
            groups.add(new ArrayList<>());
        }
        groupIdx(groups, nums);

        FenwickTree zeroTracker = new FenwickTree(n);
        int i = 0;
        while (i < n) {
            if (nums[i] == 0) {
                zeroTracker.mark(i, 1);
            }
            i++;
        }

        int res = 0;
        int val = 1;
        while (val <= peak) {
            if (!groups.get(val).isEmpty()) {
                res += countOperations(groups.get(val), zeroTracker);
            }
            val++;
        }

        return res;
    }
}

class FenwickTree {
    private int[] BIT;
    private int len;

    public FenwickTree(int size) {
        len = size;
        BIT = new int[size + 2];
    }

    public void mark(int idx, int val) {
        idx++;
        while (idx <= len) {
            BIT[idx] += val;
            idx += (idx & -idx);
        }
    }

    public int sum(int idx) {
        idx++;
        int res = 0;
        while (idx > 0) {
            res += BIT[idx];
            idx -= (idx & -idx);
        }
        return res;
    }

    public int rangeCount(int l, int r) {
        if (l > r)
            return 0;
        return sum(r) - sum(l - 1);
    }
}
