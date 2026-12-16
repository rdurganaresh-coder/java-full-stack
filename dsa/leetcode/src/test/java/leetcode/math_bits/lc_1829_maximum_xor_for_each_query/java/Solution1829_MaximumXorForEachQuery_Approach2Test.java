package leetcode.math_bits.lc_1829_maximum_xor_for_each_query.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1829_MaximumXorForEachQuery_Approach2}.
 * Problem: Maximum XOR for Each Query - https://leetcode.com/problems/maximum-xor-for-each-query/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1829_MaximumXorForEachQuery_Approach2Test {

    private final Solution1829_MaximumXorForEachQuery_Approach2 solution = new Solution1829_MaximumXorForEachQuery_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1,3], maximumBit = 2
        // Output: [0,3,2,3]
        int[] nums = new int[]{0, 1, 1, 3};
        int maximumBit = 2;
        int[] expected = new int[]{0, 3, 2, 3};

        int[] actual = solution.getMaximumXor(nums, maximumBit);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,4,7], maximumBit = 3
        // Output: [5,2,6,5]
        int[] nums = new int[]{2, 3, 4, 7};
        int maximumBit = 3;
        int[] expected = new int[]{5, 2, 6, 5};

        int[] actual = solution.getMaximumXor(nums, maximumBit);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1,2,2,5,7], maximumBit = 3
        // Output: [4,3,6,4,6,7]
        int[] nums = new int[]{0, 1, 2, 2, 5, 7};
        int maximumBit = 3;
        int[] expected = new int[]{4, 3, 6, 4, 6, 7};

        int[] actual = solution.getMaximumXor(nums, maximumBit);

        assertArrayEquals(expected, actual);
    }
}
