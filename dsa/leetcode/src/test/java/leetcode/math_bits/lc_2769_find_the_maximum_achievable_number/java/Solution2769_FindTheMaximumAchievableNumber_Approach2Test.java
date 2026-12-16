package leetcode.math_bits.lc_2769_find_the_maximum_achievable_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2769_FindTheMaximumAchievableNumber_Approach2}.
 * Problem: Find the Maximum Achievable Number - https://leetcode.com/problems/find-the-maximum-achievable-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2769_FindTheMaximumAchievableNumber_Approach2Test {

    private final Solution2769_FindTheMaximumAchievableNumber_Approach2 solution = new Solution2769_FindTheMaximumAchievableNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 4, t = 1
        // Output: 6
        int num = 4;
        int t = 1;
        int expected = 6;

        int actual = solution.theMaximumAchievableX(num, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 3, t = 2
        // Output: 7
        int num = 3;
        int t = 2;
        int expected = 7;

        int actual = solution.theMaximumAchievableX(num, t);

        assertEquals(expected, actual);
    }
}
