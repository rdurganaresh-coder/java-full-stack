package leetcode.binary_search.lc_0878_nth_magical_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0878_NthMagicalNumber_Approach1}.
 * Problem: Nth Magical Number - https://leetcode.com/problems/nth-magical-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0878_NthMagicalNumber_Approach1Test {

    private final Solution0878_NthMagicalNumber_Approach1 solution = new Solution0878_NthMagicalNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, a = 2, b = 3
        // Output: 2
        int n = 1;
        int a = 2;
        int b = 3;
        int expected = 2;

        int actual = solution.nthMagicalNumber(n, a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, a = 2, b = 3
        // Output: 6
        int n = 4;
        int a = 2;
        int b = 3;
        int expected = 6;

        int actual = solution.nthMagicalNumber(n, a, b);

        assertEquals(expected, actual);
    }
}
