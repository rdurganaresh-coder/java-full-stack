package leetcode.binary_search.lc_0633_sum_of_square_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0633_SumOfSquareNumbers_Approach1}.
 * Problem: Sum of Square Numbers - https://leetcode.com/problems/sum-of-square-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0633_SumOfSquareNumbers_Approach1Test {

    private final Solution0633_SumOfSquareNumbers_Approach1 solution = new Solution0633_SumOfSquareNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  c = 5
        // Output: true
        int c = 5;
        boolean expected = true;

        boolean actual = solution.judgeSquareSum(c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  c = 3
        // Output: false
        int c = 3;
        boolean expected = false;

        boolean actual = solution.judgeSquareSum(c);

        assertEquals(expected, actual);
    }
}
