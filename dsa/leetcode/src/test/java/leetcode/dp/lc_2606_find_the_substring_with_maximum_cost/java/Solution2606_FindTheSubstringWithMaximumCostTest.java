package leetcode.dp.lc_2606_find_the_substring_with_maximum_cost.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2606_FindTheSubstringWithMaximumCost}.
 * Problem: Find the Substring With Maximum Cost - https://leetcode.com/problems/find-the-substring-with-maximum-cost/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2606_FindTheSubstringWithMaximumCostTest {

    private final Solution2606_FindTheSubstringWithMaximumCost solution = new Solution2606_FindTheSubstringWithMaximumCost();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "adaa", chars = "d", vals = [-1000]
        // Output: 2
        String s = "adaa";
        String chars = "d";
        int[] vals = new int[]{-1000};
        int expected = 2;

        int actual = solution.maximumCostSubstring(s, chars, vals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc", chars = "abc", vals = [-1,-1,-1]
        // Output: 0
        String s = "abc";
        String chars = "abc";
        int[] vals = new int[]{-1, -1, -1};
        int expected = 0;

        int actual = solution.maximumCostSubstring(s, chars, vals);

        assertEquals(expected, actual);
    }
}
