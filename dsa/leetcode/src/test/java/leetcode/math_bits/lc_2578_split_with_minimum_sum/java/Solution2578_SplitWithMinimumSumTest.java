package leetcode.math_bits.lc_2578_split_with_minimum_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2578_SplitWithMinimumSum}.
 * Problem: Split With Minimum Sum - https://leetcode.com/problems/split-with-minimum-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2578_SplitWithMinimumSumTest {

    private final Solution2578_SplitWithMinimumSum solution = new Solution2578_SplitWithMinimumSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 4325
        // Output: 59
        int num = 4325;
        int expected = 59;

        int actual = solution.splitNum(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 687
        // Output: 75
        int num = 687;
        int expected = 75;

        int actual = solution.splitNum(num);

        assertEquals(expected, actual);
    }
}
