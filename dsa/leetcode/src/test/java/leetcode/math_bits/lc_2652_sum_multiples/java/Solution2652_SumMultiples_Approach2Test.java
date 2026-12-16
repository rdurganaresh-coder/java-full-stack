package leetcode.math_bits.lc_2652_sum_multiples.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2652_SumMultiples_Approach2}.
 * Problem: Sum Multiples - https://leetcode.com/problems/sum-multiples/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2652_SumMultiples_Approach2Test {

    private final Solution2652_SumMultiples_Approach2 solution = new Solution2652_SumMultiples_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7
        // Output: 21
        int n = 7;
        int expected = 21;

        int actual = solution.sumOfMultiples(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 40
        int n = 10;
        int expected = 40;

        int actual = solution.sumOfMultiples(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 9
        // Output: 30
        int n = 9;
        int expected = 30;

        int actual = solution.sumOfMultiples(n);

        assertEquals(expected, actual);
    }
}
