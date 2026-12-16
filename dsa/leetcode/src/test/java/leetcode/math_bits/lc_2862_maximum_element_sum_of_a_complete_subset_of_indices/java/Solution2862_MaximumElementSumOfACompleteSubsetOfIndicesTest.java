package leetcode.math_bits.lc_2862_maximum_element_sum_of_a_complete_subset_of_indices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2862_MaximumElementSumOfACompleteSubsetOfIndices}.
 * Problem: Maximum Element-Sum of a Complete Subset of Indices - https://leetcode.com/problems/maximum-element-sum-of-a-complete-subset-of-indices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2862_MaximumElementSumOfACompleteSubsetOfIndicesTest {

    private final Solution2862_MaximumElementSumOfACompleteSubsetOfIndices solution = new Solution2862_MaximumElementSumOfACompleteSubsetOfIndices();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,7,3,5,7,2,4,9]
        // Output: 16
        List<Integer> nums = new ArrayList<>(List.of(8, 7, 3, 5, 7, 2, 4, 9));
        long expected = 16L;

        long actual = solution.maximumSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [8,10,3,8,1,13,7,9,4]
        // Output: 20
        List<Integer> nums = new ArrayList<>(List.of(8, 10, 3, 8, 1, 13, 7, 9, 4));
        long expected = 20L;

        long actual = solution.maximumSum(nums);

        assertEquals(expected, actual);
    }
}
