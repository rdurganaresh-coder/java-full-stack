package leetcode.stacks_queues.lc_1963_minimum_number_of_swaps_to_make_the_string_balanced.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3}.
 * Problem: Minimum Number of Swaps to Make the String Balanced - https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3Test {

    private final Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3 solution = new Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "][]["
        // Output: 1
        String s = "][][";
        int expected = 1;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "]]][[["
        // Output: 2
        String s = "]]][[[";
        int expected = 2;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "[]"
        // Output: 0
        String s = "[]";
        int expected = 0;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }
}
