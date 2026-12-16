package leetcode.math_bits.lc_1304_find_n_unique_integers_sum_up_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1304_FindNUniqueIntegersSumUpToZero_Approach1}.
 * Problem: Find N Unique Integers Sum up to Zero - https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1304_FindNUniqueIntegersSumUpToZero_Approach1Test {

    private final Solution1304_FindNUniqueIntegersSumUpToZero_Approach1 solution = new Solution1304_FindNUniqueIntegersSumUpToZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: [-7,-1,1,3,4]
        int n = 5;
        int[] expected = new int[]{-7, -1, 1, 3, 4};

        int[] actual = solution.sumZero(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: [-1,0,1]
        int n = 3;
        int[] expected = new int[]{-1, 0, 1};

        int[] actual = solution.sumZero(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1
        // Output: [0]
        int n = 1;
        int[] expected = new int[]{0};

        int[] actual = solution.sumZero(n);

        assertArrayEquals(expected, actual);
    }
}
