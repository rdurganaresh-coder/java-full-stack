package leetcode.design.lc_0384_shuffle_an_array.java;

// Problem: Shuffle an Array
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/shuffle-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #384 - Shuffle an Array (Medium)
 *
 * Given an integer array nums, design an algorithm to randomly shuffle the array. All permutations of the
 * array should be equally likely as a result of the shuffling.
 *
 * Implement the Solution class:
 *
 * - Solution(int[] nums) Initializes the object with the integer array nums.
 *
 * - int[] reset() Resets the array to its original configuration and returns it.
 *
 * - int[] shuffle() Returns a random shuffling of the array.
 *
 * Example 1:
 *
 * Input
 * ["Solution", "shuffle", "reset", "shuffle"]
 * [[[1, 2, 3]], [], [], []]
 * Output
 * [null, [3, 1, 2], [1, 2, 3], [1, 3, 2]]
 *
 * Explanation
 * Solution solution = new Solution([1, 2, 3]);
 * solution.shuffle();    // Shuffle the array [1,2,3] and return its result.
 *                        // Any permutation of [1,2,3] must be equally likely to be returned.
 *                        // Example: return [3, 1, 2]
 * solution.reset();      // Resets the array back to its original configuration [1,2,3]. Return [1, 2, 3]
 * solution.shuffle();    // Returns the random shuffling of array [1,2,3]. Example: return [1, 3, 2]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 50
 *
 * - -10^6 <= nums[i] <= 10^6
 *
 * - All the elements of nums are unique.
 *
 * - At most 10^4 calls in total will be made to reset and shuffle.
 */
public class Solution0384_ShuffleAnArray_Approach2 {
    private int[] array;
    private int[] original;

    Random rand = new Random();

    private int randRange(int min, int max) {
        return rand.nextInt(max - min) + min;
    }

    private void swapAt(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public Solution0384_ShuffleAnArray_Approach2(int[] nums) {
        array = nums;
        original = nums.clone();
    }
    
    public int[] reset() {
        array = original;
        original = original.clone();
        return original;
    }
    
    public int[] shuffle() {
        for (int i = 0; i < array.length; i++) {
            swapAt(i, randRange(i, array.length));
        }
        return array;
    }
}
