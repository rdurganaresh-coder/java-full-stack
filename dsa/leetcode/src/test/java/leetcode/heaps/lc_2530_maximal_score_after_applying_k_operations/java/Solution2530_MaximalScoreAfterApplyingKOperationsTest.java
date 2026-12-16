package leetcode.heaps.lc_2530_maximal_score_after_applying_k_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2530_MaximalScoreAfterApplyingKOperations}.
 * Problem: Maximal Score After Applying K Operations - https://leetcode.com/problems/maximal-score-after-applying-k-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2530_MaximalScoreAfterApplyingKOperationsTest {

    private final Solution2530_MaximalScoreAfterApplyingKOperations solution = new Solution2530_MaximalScoreAfterApplyingKOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,10,10,10,10], k = 5
        // Output: 50
        int[] nums = new int[]{10, 10, 10, 10, 10};
        int k = 5;
        long expected = 50L;

        long actual = solution.maxKelements(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,3,3,3], k = 3
        // Output: 17
        int[] nums = new int[]{1, 10, 3, 3, 3};
        int k = 3;
        long expected = 17L;

        long actual = solution.maxKelements(nums, k);

        assertEquals(expected, actual);
    }
}
