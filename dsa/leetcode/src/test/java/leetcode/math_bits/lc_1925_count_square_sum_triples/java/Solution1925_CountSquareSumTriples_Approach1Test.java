package leetcode.math_bits.lc_1925_count_square_sum_triples.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1925_CountSquareSumTriples_Approach1}.
 * Problem: Count Square Sum Triples - https://leetcode.com/problems/count-square-sum-triples/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1925_CountSquareSumTriples_Approach1Test {

    private final Solution1925_CountSquareSumTriples_Approach1 solution = new Solution1925_CountSquareSumTriples_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 2
        int n = 5;
        int expected = 2;

        int actual = solution.countTriples(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 4
        int n = 10;
        int expected = 4;

        int actual = solution.countTriples(n);

        assertEquals(expected, actual);
    }
}
