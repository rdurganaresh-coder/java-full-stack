package leetcode.dp.lc_2712_minimum_cost_to_make_all_characters_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1}.
 * Problem: Minimum Cost to Make All Characters Equal - https://leetcode.com/problems/minimum-cost-to-make-all-characters-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1Test {

    private final Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1 solution = new Solution2712_MinimumCostToMakeAllCharactersEqual_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0011"
        // Output: 2
        String s = "0011";
        long expected = 2L;

        long actual = solution.minimumCost(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "010101"
        // Output: 9
        String s = "010101";
        long expected = 9L;

        long actual = solution.minimumCost(s);

        assertEquals(expected, actual);
    }
}
