package leetcode.arrays.lc_2587_rearrange_array_to_maximize_prefix_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2587_RearrangeArrayToMaximizePrefixScore}.
 * Problem: Rearrange Array to Maximize Prefix Score - https://leetcode.com/problems/rearrange-array-to-maximize-prefix-score/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2587_RearrangeArrayToMaximizePrefixScoreTest {

    private final Solution2587_RearrangeArrayToMaximizePrefixScore solution = new Solution2587_RearrangeArrayToMaximizePrefixScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,-1,0,1,-3,3,-3]
        // Output: 6
        int[] nums = new int[]{2, -1, 0, 1, -3, 3, -3};
        int expected = 6;

        int actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-2,-3,0]
        // Output: 0
        int[] nums = new int[]{-2, -3, 0};
        int expected = 0;

        int actual = solution.maxScore(nums);

        assertEquals(expected, actual);
    }
}
