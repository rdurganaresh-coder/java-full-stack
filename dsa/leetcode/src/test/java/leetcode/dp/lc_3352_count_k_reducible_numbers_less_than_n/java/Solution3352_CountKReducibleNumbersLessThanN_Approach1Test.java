package leetcode.dp.lc_3352_count_k_reducible_numbers_less_than_n.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3352_CountKReducibleNumbersLessThanN_Approach1}.
 * Problem: Count K-Reducible Numbers Less Than N - https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3352_CountKReducibleNumbersLessThanN_Approach1Test {

    private final Solution3352_CountKReducibleNumbersLessThanN_Approach1 solution = new Solution3352_CountKReducibleNumbersLessThanN_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "111", k = 1
        // Output: 3
        String s = "111";
        int k = 1;
        int expected = 3;

        int actual = solution.countKReducibleNumbers(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1000", k = 2
        // Output: 6
        String s = "1000";
        int k = 2;
        int expected = 6;

        int actual = solution.countKReducibleNumbers(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1", k = 3
        // Output: 0
        String s = "1";
        int k = 3;
        int expected = 0;

        int actual = solution.countKReducibleNumbers(s, k);

        assertEquals(expected, actual);
    }
}
