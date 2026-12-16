package leetcode.heaps.lc_3049_earliest_second_to_mark_indices_ii.java;

// Problem: Earliest Second to Mark Indices II
// Approach 1/2: Greedy + Heap [EXPLAINED]
// Source: https://leetcode.com/problems/earliest-second-to-mark-indices-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3049 - Earliest Second to Mark Indices II (Hard)
 *
 * You are given two 1-indexed integer arrays, nums and, changeIndices, having lengths n and m, respectively.
 *
 * Initially, all indices in nums are unmarked. Your task is to mark all indices in nums.
 *
 * In each second, s, in order from 1 to m (inclusive), you can perform one of the following operations:
 *
 * - Choose an index i in the range [1, n] and decrement nums[i] by 1.
 *
 * - Set nums[changeIndices[s]] to any non-negative value.
 *
 * - Choose an index i in the range [1, n], where nums[i] is equal to 0, and mark index i.
 *
 * - Do nothing.
 *
 * Return an integer denoting the earliest second in the range [1, m] when all indices in nums can be marked
 * by choosing operations optimally, or -1 if it is impossible.
 *
 * Example 1:
 *
 * Input: nums = [3,2,3], changeIndices = [1,3,2,2,2,2,3]
 * Output: 6
 * Explanation: In this example, we have 7 seconds. The following operations can be performed to mark all
 * indices:
 * Second 1: Set nums[changeIndices[1]] to 0. nums becomes [0,2,3].
 * Second 2: Set nums[changeIndices[2]] to 0. nums becomes [0,2,0].
 * Second 3: Set nums[changeIndices[3]] to 0. nums becomes [0,0,0].
 * Second 4: Mark index 1, since nums[1] is equal to 0.
 * Second 5: Mark index 2, since nums[2] is equal to 0.
 * Second 6: Mark index 3, since nums[3] is equal to 0.
 * Now all indices have been marked.
 * It can be shown that it is not possible to mark all indices earlier than the 6th second.
 * Hence, the answer is 6.
 *
 * Example 2:
 *
 * Input: nums = [0,0,1,2], changeIndices = [1,2,1,2,1,2,1,2]
 * Output: 7
 * Explanation: In this example, we have 8 seconds. The following operations can be performed to mark all
 * indices:
 * Second 1: Mark index 1, since nums[1] is equal to 0.
 * Second 2: Mark index 2, since nums[2] is equal to 0.
 * Second 3: Decrement index 4 by one. nums becomes [0,0,1,1].
 * Second 4: Decrement index 4 by one. nums becomes [0,0,1,0].
 * Second 5: Decrement index 3 by one. nums becomes [0,0,0,0].
 * Second 6: Mark index 3, since nums[3] is equal to 0.
 * Second 7: Mark index 4, since nums[4] is equal to 0.
 * Now all indices have been marked.
 * It can be shown that it is not possible to mark all indices earlier than the 7th second.
 * Hence, the answer is 7.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3], changeIndices = [1,2,3]
 * Output: -1
 * Explanation: In this example, it can be shown that it is impossible to mark all indices, as we don't have
 * enough seconds.
 * Hence, the answer is -1.
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 5000
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 1 <= m == changeIndices.length <= 5000
 *
 * - 1 <= changeIndices[i] <= n
 */
public class Solution3049_EarliestSecondToMarkIndicesIi_Approach1 {
    public boolean check(int[] nums, int[] changeIndices, int mid) {
        int n = nums.length;
        int m = changeIndices.length;

        long tot = 0;
        for (int num : nums) {
            tot += num;
        }

        java.util.PriorityQueue<Integer> pq = new java.util.PriorityQueue<>();
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();

        for (int i = 0; i < mid; i++) {
            if (!mp.containsKey(changeIndices[i])) {
                mp.put(changeIndices[i], i);
            }
        }

        long mark = 1;

        for (int i = mid - 1; i >= 0; i--) {
            if (nums[changeIndices[i] - 1] == 0) {
                mark++;
            } else if (mp.get(changeIndices[i]) == i) {
                pq.offer(nums[changeIndices[i] - 1]);
                mark--;
                tot -= nums[changeIndices[i] - 1];
                if (mark < 0) {
                    mark += 2;
                    tot += pq.poll();
                }
            } else {
                mark++;
            }
        }

        long toti = tot + n + pq.size();
        return toti <= (mid + 1);
    }

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        int n = nums.length;
        int m = changeIndices.length;

        int low = 0;
        int high = m - 1;

        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (check(nums, changeIndices, mid)) {
                ans = mid + 1;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
