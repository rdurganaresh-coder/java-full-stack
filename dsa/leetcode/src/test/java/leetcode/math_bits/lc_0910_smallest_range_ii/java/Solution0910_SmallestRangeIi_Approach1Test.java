package leetcode.math_bits.lc_0910_smallest_range_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0910_SmallestRangeIi_Approach1}.
 * Problem: Smallest Range II - https://leetcode.com/problems/smallest-range-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0910_SmallestRangeIi_Approach1Test {

    private final Solution0910_SmallestRangeIi_Approach1 solution = new Solution0910_SmallestRangeIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1], k = 0
        // Output: 0
        int[] A = new int[]{1};
        int K = 0;
        int expected = 0;

        int actual = solution.smallestRangeII(A, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,10], k = 2
        // Output: 6
        int[] A = new int[]{0, 10};
        int K = 2;
        int expected = 6;

        int actual = solution.smallestRangeII(A, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,6], k = 3
        // Output: 3
        int[] A = new int[]{1, 3, 6};
        int K = 3;
        int expected = 3;

        int actual = solution.smallestRangeII(A, K);

        assertEquals(expected, actual);
    }
}
