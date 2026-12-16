package leetcode.graphs.lc_0753_cracking_the_safe.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0753_CrackingTheSafe}.
 * Problem: Cracking the Safe - https://leetcode.com/problems/cracking-the-safe/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0753_CrackingTheSafeTest {

    private final Solution0753_CrackingTheSafe solution = new Solution0753_CrackingTheSafe();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 2
        // Output: "10"
        int n = 1;
        int k = 2;
        String expected = "10";

        String actual = solution.crackSafe(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, k = 2
        // Output: "01100"
        int n = 2;
        int k = 2;
        String expected = "01100";

        String actual = solution.crackSafe(n, k);

        assertEquals(expected, actual);
    }
}
