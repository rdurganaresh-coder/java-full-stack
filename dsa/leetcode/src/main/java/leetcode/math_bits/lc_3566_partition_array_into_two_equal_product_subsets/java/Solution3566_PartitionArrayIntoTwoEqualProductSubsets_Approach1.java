package leetcode.math_bits.lc_3566_partition_array_into_two_equal_product_subsets.java;

// Problem: Partition Array into Two Equal Product Subsets
// Approach 1/3: Using Bitmask [C++/Python/Java]
// Source: https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/

import java.util.*;

import java.math.BigInteger;
/**
 * [PROBLEM STATEMENT]
 * #3566 - Partition Array into Two Equal Product Subsets (Medium)
 *
 * You are given an integer array nums containing distinct positive integers and an integer target.
 *
 * Determine if you can partition nums into two non-empty disjoint subsets, with each element belonging to
 * exactly one subset, such that the product of the elements in each subset is equal to target.
 *
 * Return true if such a partition exists and false otherwise.
 *
 * A subset of an array is a selection of elements of the array.
 *
 * Example 1:
 *
 * Input: nums = [3,1,6,8,4], target = 24
 *
 * Output: true
 *
 * Explanation: The subsets [3, 8] and [1, 6, 4] each have a product of 24. Hence, the output is true.
 *
 * Example 2:
 *
 * Input: nums = [2,5,3,7], target = 15
 *
 * Output: false
 *
 * Explanation: There is no way to partition nums into two non-empty disjoint subsets such that both subsets
 * have a product of 15. Hence, the output is false.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 12
 *
 * - 1 <= target <= 10^15
 *
 * - 1 <= nums[i] <= 100
 *
 * - All elements of nums are distinct.
 */
public class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach1 {
    public boolean checkEqualPartitions(int[] nums, long target) {
        int n = nums.length;
        BigInteger T = BigInteger.valueOf(target);
        for (int mask = 1; mask <= (1 << n) - 1; mask++) {
            BigInteger[] a = { BigInteger.ONE, BigInteger.ONE };
            for (int i = 0; i < n; i++) {
                int idx = ((mask >> i) & 1) == 1 ? 1 : 0;
                a[idx] = a[idx].multiply(BigInteger.valueOf(nums[i]));
            }
            if (a[0].equals(T) && a[0].equals(a[1]))
                return true;
        }
        return false;
    }
}
