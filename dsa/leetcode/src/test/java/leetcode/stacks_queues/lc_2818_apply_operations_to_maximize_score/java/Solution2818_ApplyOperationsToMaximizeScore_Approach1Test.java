package leetcode.stacks_queues.lc_2818_apply_operations_to_maximize_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2818_ApplyOperationsToMaximizeScore_Approach1}.
 * Problem: Apply Operations to Maximize Score - https://leetcode.com/problems/apply-operations-to-maximize-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2818_ApplyOperationsToMaximizeScore_Approach1Test {

    private final Solution2818_ApplyOperationsToMaximizeScore_Approach1 solution = new Solution2818_ApplyOperationsToMaximizeScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,3,9,3,8], k = 2
        // Output: 81
        List<Integer> nums = new ArrayList<>(List.of(8, 3, 9, 3, 8));
        int k = 2;
        int expected = 81;

        int actual = solution.maximumScore(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [19,12,14,6,10,18], k = 3
        // Output: 4788
        List<Integer> nums = new ArrayList<>(List.of(19, 12, 14, 6, 10, 18));
        int k = 3;
        int expected = 4788;

        int actual = solution.maximumScore(nums, k);

        assertEquals(expected, actual);
    }
}
