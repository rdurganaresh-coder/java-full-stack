package leetcode.arrays.lc_0330_patching_array.java;

// Problem: Patching Array
// Approach 1/1: ✅✅Fastest 💯💯 Efficient 💎💎Simplest Solution 🏃‍♂️🏃‍♂️DryRun🔥🔥
// Source: https://leetcode.com/problems/patching-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #330 - Patching Array (Hard)
 *
 * Given a sorted integer array nums and an integer n, add/patch elements to the array such that any number
 * in the range [1, n] inclusive can be formed by the sum of some elements in the array.
 *
 * Return the minimum number of patches required.
 *
 * Example 1:
 *
 * Input: nums = [1,3], n = 6
 * Output: 1
 * Explanation:
 * Combinations of nums are [1], [3], [1,3], which form possible sums of: 1, 3, 4.
 * Now if we add/patch 2 to nums, the combinations are: [1], [2], [3], [1,3], [2,3], [1,2,3].
 * Possible sums are 1, 2, 3, 4, 5, 6, which now covers the range [1, 6].
 * So we only need 1 patch.
 *
 * Example 2:
 *
 * Input: nums = [1,5,10], n = 20
 * Output: 2
 * Explanation: The two patches can be [2, 4].
 *
 * Example 3:
 *
 * Input: nums = [1,2,2], n = 5
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 10^4
 *
 * - nums is sorted in ascending order.
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0330_PatchingArray
{
public
    int minPatches(int[] nums, int n)
    {
        long currentSum = 1; // Tracks the smallest number that cannot be formed
        int patches = 0;     // Number of patches added
        int index = 0;       // Index to iterate through the nums array

        // Continue until we can form numbers up to n
        while (currentSum <= n)
        {
            // If current index lies in the array 
            //and the current value is less than equal to the currentSum
            if (index < nums.length && nums[index] <= currentSum)
            {
                // If the current number in nums can be added to currentSum
                currentSum += nums[index]; // Include nums[index] in the range
                index++;
            }
            else
            {
                // Add a patch (currentSum itself) to cover the range up to currentSum * 2 - 1
                currentSum += currentSum;
                patches++;
            }
        }
        return patches;
    }
}
