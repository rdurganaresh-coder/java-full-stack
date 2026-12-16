package leetcode.binary_search.lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii.java;

// Problem: Maximum Frequency of an Element After Performing Operations II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3347 - Maximum Frequency of an Element After Performing Operations II (Hard)
 *
 * You are given an integer array nums and two integers k and numOperations.
 *
 * You must perform an operation numOperations times on nums, where in each operation you:
 *
 * - Select an index i that was not selected in any previous operations.
 *
 * - Add an integer in the range [-k, k] to nums[i].
 *
 * Return the maximum possible frequency of any element in nums after performing the operations.
 *
 * Example 1:
 *
 * Input: nums = [1,4,5], k = 1, numOperations = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can achieve a maximum frequency of two by:
 *
 * - Adding 0 to nums[1], after which nums becomes [1, 4, 5].
 *
 * - Adding -1 to nums[2], after which nums becomes [1, 4, 4].
 *
 * Example 2:
 *
 * Input: nums = [5,11,20,20], k = 5, numOperations = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can achieve a maximum frequency of two by:
 *
 * - Adding 0 to nums[1].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 *
 * - 0 <= numOperations <= nums.length
 */
public class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1 {

    public int maxFrequency(int[] nums, int k, int numOperations) {
        Arrays.sort(nums);
        int ans = 0;
        Map<Integer, Integer> numCount = new HashMap<>();
        Set<Integer> modes = new TreeSet<>();

        Consumer<Integer> addMode = value -> {
            modes.add(value);
            if (value - k >= nums[0]) {
                modes.add(value - k);
            }
            if (value + k <= nums[nums.length - 1]) {
                modes.add(value + k);
            }
        };

        int lastNumIndex = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] != nums[lastNumIndex]) {
                numCount.put(nums[lastNumIndex], i - lastNumIndex);
                ans = Math.max(ans, i - lastNumIndex);
                addMode.accept(nums[lastNumIndex]);
                lastNumIndex = i;
            }
        }

        numCount.put(nums[lastNumIndex], nums.length - lastNumIndex);
        ans = Math.max(ans, nums.length - lastNumIndex);
        addMode.accept(nums[lastNumIndex]);

        IntUnaryOperator leftBound = value -> {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = (left + right) / 2;
                if (nums[mid] < value) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            return left;
        };

        IntUnaryOperator rightBound = value -> {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = (left + right + 1) / 2;
                if (nums[mid] > value) {
                    right = mid - 1;
                } else {
                    left = mid;
                }
            }
            return left;
        };

        for (int mode : modes) {
            int l = leftBound.applyAsInt(mode - k);
            int r = rightBound.applyAsInt(mode + k);
            int tempAns;
            if (numCount.containsKey(mode)) {
                tempAns = Math.min(
                    r - l + 1,
                    numCount.get(mode) + numOperations
                );
            } else {
                tempAns = Math.min(r - l + 1, numOperations);
            }
            ans = Math.max(ans, tempAns);
        }

        return ans;
    }
}
