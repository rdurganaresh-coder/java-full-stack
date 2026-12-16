package leetcode.two_pointers.lc_0457_circular_array_loop.java;

// Problem: Circular Array Loop
// Approach 1/1: 457. Circular Array Loop
// Source: https://leetcode.com/problems/circular-array-loop/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #457 - Circular Array Loop (Medium)
 *
 * You are playing a game involving a circular array of non-zero integers nums. Each nums[i] denotes the
 * number of indices forward/backward you must move if you are located at index i:
 *
 * - If nums[i] is positive, move nums[i] steps forward, and
 *
 * - If nums[i] is negative, move abs(nums[i]) steps backward.
 *
 * Since the array is circular, you may assume that moving forward from the last element puts you on the
 * first element, and moving backwards from the first element puts you on the last element.
 *
 * A cycle in the array consists of a sequence of indices seq of length k where:
 *
 * - Following the movement rules above results in the repeating index sequence seq[0] -> seq[1] -> ... ->
 * seq[k - 1] -> seq[0] -> ...
 *
 * - Every nums[seq[j]] is either all positive or all negative.
 *
 * - k > 1
 *
 * Return true if there is a cycle in nums, or false otherwise.
 *
 * Example 1:
 *
 * Input: nums = [2,-1,1,2,2]
 * Output: true
 * Explanation: The graph shows how the indices are connected. White nodes are jumping forward, while red is
 * jumping backward.
 * We can see the cycle 0 --> 2 --> 3 --> 0 --> ..., and all of its nodes are white (jumping in the same
 * direction).
 *
 * Example 2:
 *
 * Input: nums = [-1,-2,-3,-4,-5,6]
 * Output: false
 * Explanation: The graph shows how the indices are connected. White nodes are jumping forward, while red is
 * jumping backward.
 * The only cycle is of size 1, so we return false.
 *
 * Example 3:
 *
 * Input: nums = [1,-1,5,1,4]
 * Output: true
 * Explanation: The graph shows how the indices are connected. White nodes are jumping forward, while red is
 * jumping backward.
 * We can see the cycle 0 --> 1 --> 0 --> ..., and while it is of size > 1, it has a node jumping forward
 * and a node jumping backward, so it is not a cycle.
 * We can see the cycle 3 --> 4 --> 3 --> ..., and all of its nodes are white (jumping in the same direction).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5000
 *
 * - -1000 <= nums[i] <= 1000
 *
 * - nums[i] != 0
 *
 * Follow up: Could you solve it in O(n) time complexity and O(1) extra space complexity?
 */
public class Solution0457_CircularArrayLoop {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int slow = i, fast = i;
            boolean forward = nums[i] > 0;

            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward) break;

                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) break;

               fast = next(nums, fast); 
                if ((nums[fast] > 0) != forward) break;

                if (slow == fast) {
                    if (slow == next(nums, slow)) break;
                    return true;
                }
            }
        }
        return false;
    }

    private int next(int[] nums, int i) {
        int n = nums.length;
        int next = (i + nums[i]) % n;
        if (next < 0) next += n;
        return next;
    }
}
