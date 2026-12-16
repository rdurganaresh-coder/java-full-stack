package leetcode.backtracking.lc_2698_find_the_punishment_number_of_an_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2698_FindThePunishmentNumberOfAnInteger_Approach2}.
 * Problem: Find the Punishment Number of an Integer - https://leetcode.com/problems/find-the-punishment-number-of-an-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2698_FindThePunishmentNumberOfAnInteger_Approach2Test {

    private final Solution2698_FindThePunishmentNumberOfAnInteger_Approach2 solution = new Solution2698_FindThePunishmentNumberOfAnInteger_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 182
        int n = 10;
        int expected = 182;

        int actual = solution.punishmentNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 37
        // Output: 1478
        int n = 37;
        int expected = 1478;

        int actual = solution.punishmentNumber(n);

        assertEquals(expected, actual);
    }
}
