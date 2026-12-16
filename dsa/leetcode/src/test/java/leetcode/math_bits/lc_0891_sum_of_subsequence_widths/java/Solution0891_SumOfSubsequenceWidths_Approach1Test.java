package leetcode.math_bits.lc_0891_sum_of_subsequence_widths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0891_SumOfSubsequenceWidths_Approach1}.
 * Problem: Sum of Subsequence Widths - https://leetcode.com/problems/sum-of-subsequence-widths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0891_SumOfSubsequenceWidths_Approach1Test {

    private final Solution0891_SumOfSubsequenceWidths_Approach1 solution = new Solution0891_SumOfSubsequenceWidths_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3]
        // Output: 6
        int[] A = new int[]{2, 1, 3};
        int expected = 6;

        int actual = solution.sumSubseqWidths(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2]
        // Output: 0
        int[] A = new int[]{2};
        int expected = 0;

        int actual = solution.sumSubseqWidths(A);

        assertEquals(expected, actual);
    }
}
