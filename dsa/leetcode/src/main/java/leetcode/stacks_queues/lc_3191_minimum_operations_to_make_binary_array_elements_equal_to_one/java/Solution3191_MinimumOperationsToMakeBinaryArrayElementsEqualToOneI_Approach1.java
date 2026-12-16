package leetcode.stacks_queues.lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one.java;

// Problem: Minimum Operations to Make Binary Array Elements Equal to One I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3191 - Minimum Operations to Make Binary Array Elements Equal to One I (Medium)
 *
 * You are given a binary array nums.
 *
 * You can do the following operation on the array any number of times (possibly zero):
 *
 * - Choose any 3 consecutive elements from the array and flip all of them.
 *
 * Flipping an element means changing its value from 0 to 1, and from 1 to 0.
 *
 * Return the minimum number of operations required to make all elements in nums equal to 1. If it is
 * impossible, return -1.
 *
 * Example 1:
 *
 * Input: nums = [0,1,1,1,0,0]
 *
 * Output: 3
 *
 * Explanation:
 *
 * We can do the following operations:
 *
 * - Choose the elements at indices 0, 1 and 2. The resulting array is nums = [1,0,0,1,0,0].
 *
 * - Choose the elements at indices 1, 2 and 3. The resulting array is nums = [1,1,1,0,0,0].
 *
 * - Choose the elements at indices 3, 4 and 5. The resulting array is nums = [1,1,1,1,1,1].
 *
 * Example 2:
 *
 * Input: nums = [0,1,1,1]
 *
 * Output: -1
 *
 * Explanation:
 *
 * It is impossible to make all elements equal to 1.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 1
 */
public class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1 {

    public int minOperations(int[] nums) {
        Deque<Integer> flipQueue = new ArrayDeque<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            while (!flipQueue.isEmpty() && i > flipQueue.peekFirst() + 2) {
                flipQueue.pollFirst();
            }

            if ((nums[i] + flipQueue.size()) % 2 == 0) {
                if (i + 2 >= nums.length) {
                    return -1;
                }
                count++;
                flipQueue.offerLast(i);
            }
        }

        return count;
    }
}
