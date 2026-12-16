package leetcode.binary_search.lc_0754_reach_a_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0754_ReachANumber_Approach1}.
 * Problem: Reach a Number - https://leetcode.com/problems/reach-a-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0754_ReachANumber_Approach1Test {

    private final Solution0754_ReachANumber_Approach1 solution = new Solution0754_ReachANumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 2
        // Output: 3
        int target = 2;
        int expected = 3;

        int actual = solution.reachNumber(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 3
        // Output: 2
        int target = 3;
        int expected = 2;

        int actual = solution.reachNumber(target);

        assertEquals(expected, actual);
    }
}
