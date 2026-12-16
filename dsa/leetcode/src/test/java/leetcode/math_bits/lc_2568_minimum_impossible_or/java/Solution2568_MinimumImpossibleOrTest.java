package leetcode.math_bits.lc_2568_minimum_impossible_or.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2568_MinimumImpossibleOr}.
 * Problem: Minimum Impossible OR - https://leetcode.com/problems/minimum-impossible-or/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2568_MinimumImpossibleOrTest {

    private final Solution2568_MinimumImpossibleOr solution = new Solution2568_MinimumImpossibleOr();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1]
        // Output: 4
        int[] nums = new int[]{2, 1};
        int expected = 4;

        int actual = solution.minImpossibleOR(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,3,2]
        // Output: 1
        int[] nums = new int[]{5, 3, 2};
        int expected = 1;

        int actual = solution.minImpossibleOR(nums);

        assertEquals(expected, actual);
    }
}
