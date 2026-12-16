package leetcode.dp.lc_2466_count_ways_to_build_good_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2466_CountWaysToBuildGoodStrings_Approach2}.
 * Problem: Count Ways To Build Good Strings - https://leetcode.com/problems/count-ways-to-build-good-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2466_CountWaysToBuildGoodStrings_Approach2Test {

    private final Solution2466_CountWaysToBuildGoodStrings_Approach2 solution = new Solution2466_CountWaysToBuildGoodStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = 3, high = 3, zero = 1, one = 1
        // Output: 8
        int low = 3;
        int high = 3;
        int zero = 1;
        int one = 1;
        int expected = 8;

        int actual = solution.countGoodStrings(low, high, zero, one);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = 2, high = 3, zero = 1, one = 2
        // Output: 5
        int low = 2;
        int high = 3;
        int zero = 1;
        int one = 2;
        int expected = 5;

        int actual = solution.countGoodStrings(low, high, zero, one);

        assertEquals(expected, actual);
    }
}
