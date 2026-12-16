package leetcode.stacks_queues.lc_1006_clumsy_factorial.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1006_ClumsyFactorial_Approach1}.
 * Problem: Clumsy Factorial - https://leetcode.com/problems/clumsy-factorial/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1006_ClumsyFactorial_Approach1Test {

    private final Solution1006_ClumsyFactorial_Approach1 solution = new Solution1006_ClumsyFactorial_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 7
        int N = 4;
        int expected = 7;

        int actual = solution.clumsy(N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 12
        int N = 10;
        int expected = 12;

        int actual = solution.clumsy(N);

        assertEquals(expected, actual);
    }
}
