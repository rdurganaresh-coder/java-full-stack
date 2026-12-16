package leetcode.binary_search.lc_2968_apply_operations_to_maximize_frequency_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2968_ApplyOperationsToMaximizeFrequencyScore}.
 * Problem: Apply Operations to Maximize Frequency Score - https://leetcode.com/problems/apply-operations-to-maximize-frequency-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2968_ApplyOperationsToMaximizeFrequencyScoreTest {

    private final Solution2968_ApplyOperationsToMaximizeFrequencyScore solution = new Solution2968_ApplyOperationsToMaximizeFrequencyScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,6,4], k = 3
        // Output: 3
        int[] nums = new int[]{1, 2, 6, 4};
        long k = 3L;
        int expected = 3;

        int actual = solution.maxFrequencyScore(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,4,2,4], k = 0
        // Output: 3
        int[] nums = new int[]{1, 4, 4, 2, 4};
        long k = 0L;
        int expected = 3;

        int actual = solution.maxFrequencyScore(nums, k);

        assertEquals(expected, actual);
    }
}
