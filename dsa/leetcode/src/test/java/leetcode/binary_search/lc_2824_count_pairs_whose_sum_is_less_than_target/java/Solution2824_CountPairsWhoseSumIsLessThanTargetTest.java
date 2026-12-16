package leetcode.binary_search.lc_2824_count_pairs_whose_sum_is_less_than_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2824_CountPairsWhoseSumIsLessThanTarget}.
 * Problem: Count Pairs Whose Sum is Less than Target - https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2824_CountPairsWhoseSumIsLessThanTargetTest {

    private final Solution2824_CountPairsWhoseSumIsLessThanTarget solution = new Solution2824_CountPairsWhoseSumIsLessThanTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,1,2,3,1], target = 2
        // Output: 3
        int[] nums = new int[]{-1, 1, 2, 3, 1};
        int target = 2;
        int expected = 3;

        int actual = solution.countPairs(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-6,2,5,-2,-7,-1,3], target = -2
        // Output: 10
        int[] nums = new int[]{-6, 2, 5, -2, -7, -1, 3};
        int target = -2;
        int expected = 10;

        int actual = solution.countPairs(nums, target);

        assertEquals(expected, actual);
    }
}
