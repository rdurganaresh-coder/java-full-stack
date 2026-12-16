package leetcode.math_bits.lc_3395_subsequences_with_a_unique_middle_mode_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2}.
 * Problem: Subsequences with a Unique Middle Mode I - https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2Test {

    private final Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2 solution = new Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1,1,1,1]
        // Output: 6
        int[] nums = new int[]{1, 1, 1, 1, 1, 1};
        int expected = 6;

        int actual = solution.subsequencesWithMiddleMode(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2,3,3,4]
        // Output: 4
        int[] nums = new int[]{1, 2, 2, 3, 3, 4};
        int expected = 4;

        int actual = solution.subsequencesWithMiddleMode(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1,2,3,4,5,6,7,8]
        // Output: 0
        int[] nums = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8};
        int expected = 0;

        int actual = solution.subsequencesWithMiddleMode(nums);

        assertEquals(expected, actual);
    }
}
