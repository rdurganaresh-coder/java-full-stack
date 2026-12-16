package leetcode.dp.lc_1770_maximum_score_from_performing_multiplication_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1770_MaximumScoreFromPerformingMultiplicationOperations}.
 * Problem: Maximum Score from Performing Multiplication Operations - https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1770_MaximumScoreFromPerformingMultiplicationOperationsTest {

    private final Solution1770_MaximumScoreFromPerformingMultiplicationOperations solution = new Solution1770_MaximumScoreFromPerformingMultiplicationOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], multipliers = [3,2,1]
        // Output: 14
        int[] nums = new int[]{1, 2, 3};
        int[] multipliers = new int[]{3, 2, 1};
        int expected = 14;

        int actual = solution.maximumScore(nums, multipliers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-5,-3,-3,-2,7,1], multipliers = [-10,-5,3,4,6]
        // Output: 102
        int[] nums = new int[]{-5, -3, -3, -2, 7, 1};
        int[] multipliers = new int[]{-10, -5, 3, 4, 6};
        int expected = 102;

        int actual = solution.maximumScore(nums, multipliers);

        assertEquals(expected, actual);
    }
}
