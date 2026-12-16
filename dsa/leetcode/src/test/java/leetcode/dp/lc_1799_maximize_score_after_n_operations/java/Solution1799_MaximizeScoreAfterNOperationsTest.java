package leetcode.dp.lc_1799_maximize_score_after_n_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1799_MaximizeScoreAfterNOperations}.
 * Problem: Maximize Score After N Operations - https://leetcode.com/problems/maximize-score-after-n-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1799_MaximizeScoreAfterNOperationsTest {

    private final Solution1799_MaximizeScoreAfterNOperations solution = new Solution1799_MaximizeScoreAfterNOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2]
        // Output: 1
        int[] nums = new int[]{1, 2};
        int expected = 1;

        int actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,6,8]
        // Output: 11
        int[] nums = new int[]{3, 4, 6, 8};
        int expected = 11;

        int actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5,6]
        // Output: 14
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int expected = 14;

        int actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }
}
