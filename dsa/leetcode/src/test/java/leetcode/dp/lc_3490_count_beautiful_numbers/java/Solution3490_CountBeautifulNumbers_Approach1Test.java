package leetcode.dp.lc_3490_count_beautiful_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3490_CountBeautifulNumbers_Approach1}.
 * Problem: Count Beautiful Numbers - https://leetcode.com/problems/count-beautiful-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3490_CountBeautifulNumbers_Approach1Test {

    private final Solution3490_CountBeautifulNumbers_Approach1 solution = new Solution3490_CountBeautifulNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  l = 10, r = 20
        // Output: 2
        int l = 10;
        int r = 20;
        int expected = 2;

        int actual = solution.beautifulNumbers(l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  l = 1, r = 15
        // Output: 10
        int l = 1;
        int r = 15;
        int expected = 10;

        int actual = solution.beautifulNumbers(l, r);

        assertEquals(expected, actual);
    }
}
