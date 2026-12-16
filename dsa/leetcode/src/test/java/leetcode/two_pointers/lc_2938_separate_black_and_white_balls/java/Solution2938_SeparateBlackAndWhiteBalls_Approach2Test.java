package leetcode.two_pointers.lc_2938_separate_black_and_white_balls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2938_SeparateBlackAndWhiteBalls_Approach2}.
 * Problem: Separate Black and White Balls - https://leetcode.com/problems/separate-black-and-white-balls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2938_SeparateBlackAndWhiteBalls_Approach2Test {

    private final Solution2938_SeparateBlackAndWhiteBalls_Approach2 solution = new Solution2938_SeparateBlackAndWhiteBalls_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "101"
        // Output: 1
        String s = "101";
        long expected = 1L;

        long actual = solution.minimumSteps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "100"
        // Output: 2
        String s = "100";
        long expected = 2L;

        long actual = solution.minimumSteps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0111"
        // Output: 0
        String s = "0111";
        long expected = 0L;

        long actual = solution.minimumSteps(s);

        assertEquals(expected, actual);
    }
}
