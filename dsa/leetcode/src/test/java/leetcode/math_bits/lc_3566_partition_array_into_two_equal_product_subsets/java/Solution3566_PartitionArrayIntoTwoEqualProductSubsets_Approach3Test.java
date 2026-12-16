package leetcode.math_bits.lc_3566_partition_array_into_two_equal_product_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3}.
 * Problem: Partition Array into Two Equal Product Subsets - https://leetcode.com/problems/partition-array-into-two-equal-product-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3Test {

    private final Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3 solution = new Solution3566_PartitionArrayIntoTwoEqualProductSubsets_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,6,8,4], target = 24
        // Output: true
        int[] nums = new int[]{3, 1, 6, 8, 4};
        long target = 24L;
        boolean expected = true;

        boolean actual = solution.checkEqualPartitions(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,5,3,7], target = 15
        // Output: false
        int[] nums = new int[]{2, 5, 3, 7};
        long target = 15L;
        boolean expected = false;

        boolean actual = solution.checkEqualPartitions(nums, target);

        assertEquals(expected, actual);
    }
}
