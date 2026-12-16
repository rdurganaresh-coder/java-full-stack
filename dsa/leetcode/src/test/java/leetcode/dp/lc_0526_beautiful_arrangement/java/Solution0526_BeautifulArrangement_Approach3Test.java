package leetcode.dp.lc_0526_beautiful_arrangement.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0526_BeautifulArrangement_Approach3}.
 * Problem: Beautiful Arrangement - https://leetcode.com/problems/beautiful-arrangement/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0526_BeautifulArrangement_Approach3Test {

    private final Solution0526_BeautifulArrangement_Approach3 solution = new Solution0526_BeautifulArrangement_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 2
        int N = 2;
        int expected = 2;

        int actual = solution.countArrangement(N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int N = 1;
        int expected = 1;

        int actual = solution.countArrangement(N);

        assertEquals(expected, actual);
    }
}
