package leetcode.math_bits.lc_3550_smallest_index_with_digit_sum_equal_to_index.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3}.
 * Problem: Smallest Index With Digit Sum Equal to Index - https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3Test {

    private final Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3 solution = new Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2]
        // Output: 2
        int[] nums = new int[]{1, 3, 2};
        int expected = 2;

        int actual = solution.smallestIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,11]
        // Output: 1
        int[] nums = new int[]{1, 10, 11};
        int expected = 1;

        int actual = solution.smallestIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: -1
        int[] nums = new int[]{1, 2, 3};
        int expected = -1;

        int actual = solution.smallestIndex(nums);

        assertEquals(expected, actual);
    }
}
