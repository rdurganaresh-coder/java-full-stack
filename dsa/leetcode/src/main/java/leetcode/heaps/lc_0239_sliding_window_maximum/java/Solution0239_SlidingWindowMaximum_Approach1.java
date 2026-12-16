package leetcode.heaps.lc_0239_sliding_window_maximum.java;

// Problem: Sliding Window Maximum
// Approach 1/2: 【Video】Keep decreasing order in deque
// Source: https://leetcode.com/problems/sliding-window-maximum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #239 - Sliding Window Maximum (Hard)
 *
 * You are given an array of integers nums, there is a sliding window of size k which is moving from the
 * very left of the array to the very right. You can only see the k numbers in the window. Each time the
 * sliding window moves right by one position.
 *
 * Return the max sliding window.
 *
 * Example 1:
 *
 * Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
 * Output: [3,3,5,5,6,7]
 * Explanation:
 * Window position                Max
 * ---------------               -----
 * [1  3  -1] -3  5  3  6  7       3
 *  1 [3  -1  -3] 5  3  6  7       3
 *  1  3 [-1  -3  5] 3  6  7       5
 *  1  3  -1 [-3  5  3] 6  7       5
 *  1  3  -1  -3 [5  3  6] 7       6
 *  1  3  -1  -3  5 [3  6  7]      7
 *
 * Example 2:
 *
 * Input: nums = [1], k = 1
 * Output: [1]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - 1 <= k <= nums.length
 */
public class Solution0239_SlidingWindowMaximum_Approach1 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
        Deque<Integer> deque = new LinkedList<>();

        for (int idx = 0; idx < nums.length; idx++) {
            int num = nums[idx];

            while (!deque.isEmpty() && deque.getLast() < num) {
                deque.pollLast();
            }
            deque.addLast(num);

            if (idx >= k && nums[idx - k] == deque.getFirst()) {
                deque.pollFirst();
            }

            if (idx >= k - 1) {
                res.add(deque.getFirst());
            }
        }

        return res.stream().mapToInt(i -> i).toArray();        
    }
}
