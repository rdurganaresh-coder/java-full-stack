package leetcode.trees.lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1}.
 * Problem: Minimum Possible Integer After at Most K Adjacent Swaps On Digits - https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1Test {

    private final Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1 solution = new Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "4321", k = 4
        // Output: "1342"
        String num = "4321";
        int k = 4;
        String expected = "1342";

        String actual = solution.minInteger(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "100", k = 1
        // Output: "010"
        String num = "100";
        int k = 1;
        String expected = "010";

        String actual = solution.minInteger(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "36789", k = 1000
        // Output: "36789"
        String num = "36789";
        int k = 1000;
        String expected = "36789";

        String actual = solution.minInteger(num, k);

        assertEquals(expected, actual);
    }
}
