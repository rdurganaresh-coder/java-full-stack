package leetcode.two_pointers.lc_0481_magical_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0481_MagicalString_Approach1}.
 * Problem: Magical String - https://leetcode.com/problems/magical-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0481_MagicalString_Approach1Test {

    private final Solution0481_MagicalString_Approach1 solution = new Solution0481_MagicalString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6
        // Output: 3
        int n = 6;
        int expected = 3;

        int actual = solution.magicalString(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.magicalString(n);

        assertEquals(expected, actual);
    }
}
