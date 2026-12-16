package leetcode.dp.lc_2708_maximum_strength_of_a_group.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2708_MaximumStrengthOfAGroup}.
 * Problem: Maximum Strength of a Group - https://leetcode.com/problems/maximum-strength-of-a-group/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2708_MaximumStrengthOfAGroupTest {

    private final Solution2708_MaximumStrengthOfAGroup solution = new Solution2708_MaximumStrengthOfAGroup();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,-1,-5,2,5,-9]
        // Output: 1350
        int[] nums = new int[]{3, -1, -5, 2, 5, -9};
        long expected = 1350L;

        long actual = solution.maxStrength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-4,-5,-4]
        // Output: 20
        int[] nums = new int[]{-4, -5, -4};
        long expected = 20L;

        long actual = solution.maxStrength(nums);

        assertEquals(expected, actual);
    }
}
