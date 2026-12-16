package leetcode.math_bits.lc_2549_count_distinct_numbers_on_board.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2549_CountDistinctNumbersOnBoard}.
 * Problem: Count Distinct Numbers on Board - https://leetcode.com/problems/count-distinct-numbers-on-board/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2549_CountDistinctNumbersOnBoardTest {

    private final Solution2549_CountDistinctNumbersOnBoard solution = new Solution2549_CountDistinctNumbersOnBoard();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 4
        int n = 5;
        int expected = 4;

        int actual = solution.distinctIntegers(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 2
        int n = 3;
        int expected = 2;

        int actual = solution.distinctIntegers(n);

        assertEquals(expected, actual);
    }
}
