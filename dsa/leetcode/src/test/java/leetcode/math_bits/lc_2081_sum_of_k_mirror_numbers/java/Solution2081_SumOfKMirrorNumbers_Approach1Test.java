package leetcode.math_bits.lc_2081_sum_of_k_mirror_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2081_SumOfKMirrorNumbers_Approach1}.
 * Problem: Sum of k-Mirror Numbers - https://leetcode.com/problems/sum-of-k-mirror-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2081_SumOfKMirrorNumbers_Approach1Test {

    private final Solution2081_SumOfKMirrorNumbers_Approach1 solution = new Solution2081_SumOfKMirrorNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 2, n = 5
        // Output: 25
        int k = 2;
        int n = 5;
        long expected = 25L;

        long actual = solution.kMirror(k, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 3, n = 7
        // Output: 499
        int k = 3;
        int n = 7;
        long expected = 499L;

        long actual = solution.kMirror(k, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 7, n = 17
        // Output: 20379000
        int k = 7;
        int n = 17;
        long expected = 20379000L;

        long actual = solution.kMirror(k, n);

        assertEquals(expected, actual);
    }
}
