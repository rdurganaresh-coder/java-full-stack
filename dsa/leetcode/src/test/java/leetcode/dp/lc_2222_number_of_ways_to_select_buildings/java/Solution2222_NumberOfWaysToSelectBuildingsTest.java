package leetcode.dp.lc_2222_number_of_ways_to_select_buildings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2222_NumberOfWaysToSelectBuildings}.
 * Problem: Number of Ways to Select Buildings - https://leetcode.com/problems/number-of-ways-to-select-buildings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2222_NumberOfWaysToSelectBuildingsTest {

    private final Solution2222_NumberOfWaysToSelectBuildings solution = new Solution2222_NumberOfWaysToSelectBuildings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "001101"
        // Output: 6
        String s = "001101";
        long expected = 6L;

        long actual = solution.numberOfWays(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "11100"
        // Output: 0
        String s = "11100";
        long expected = 0L;

        long actual = solution.numberOfWays(s);

        assertEquals(expected, actual);
    }
}
