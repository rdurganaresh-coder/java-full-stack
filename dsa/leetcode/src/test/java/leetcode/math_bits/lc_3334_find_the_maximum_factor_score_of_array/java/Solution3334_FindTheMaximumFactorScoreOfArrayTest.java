package leetcode.math_bits.lc_3334_find_the_maximum_factor_score_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3334_FindTheMaximumFactorScoreOfArray}.
 * Problem: Find the Maximum Factor Score of Array - https://leetcode.com/problems/find-the-maximum-factor-score-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3334_FindTheMaximumFactorScoreOfArrayTest {

    private final Solution3334_FindTheMaximumFactorScoreOfArray solution = new Solution3334_FindTheMaximumFactorScoreOfArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,8,16]
        // Output: 64
        int[] nums = new int[]{2, 4, 8, 16};
        long expected = 64L;

        long actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 60
        int[] nums = new int[]{1, 2, 3, 4, 5};
        long expected = 60L;

        long actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3]
        // Output: 9
        int[] nums = new int[]{3};
        long expected = 9L;

        long actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }
}
