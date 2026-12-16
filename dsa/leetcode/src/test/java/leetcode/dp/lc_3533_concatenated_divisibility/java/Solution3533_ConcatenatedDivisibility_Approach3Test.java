package leetcode.dp.lc_3533_concatenated_divisibility.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3533_ConcatenatedDivisibility_Approach3}.
 * Problem: Concatenated Divisibility - https://leetcode.com/problems/concatenated-divisibility/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3533_ConcatenatedDivisibility_Approach3Test {

    private final Solution3533_ConcatenatedDivisibility_Approach3 solution = new Solution3533_ConcatenatedDivisibility_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,12,45], k = 5
        // Output: [3,12,45]
        int[] nums = new int[]{3, 12, 45};
        int k = 5;
        int[] expected = new int[]{3, 12, 45};

        int[] actual = solution.concatenatedDivisibility(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,5], k = 10
        // Output: [5,10]
        int[] nums = new int[]{10, 5};
        int k = 10;
        int[] expected = new int[]{5, 10};

        int[] actual = solution.concatenatedDivisibility(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], k = 5
        // Output: []
        int[] nums = new int[]{1, 2, 3};
        int k = 5;
        int[] expected = new int[]{};

        int[] actual = solution.concatenatedDivisibility(nums, k);

        assertArrayEquals(expected, actual);
    }
}
