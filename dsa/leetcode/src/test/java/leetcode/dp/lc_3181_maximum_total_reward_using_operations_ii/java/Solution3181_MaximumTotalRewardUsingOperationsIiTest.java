package leetcode.dp.lc_3181_maximum_total_reward_using_operations_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3181_MaximumTotalRewardUsingOperationsIi}.
 * Problem: Maximum Total Reward Using Operations II - https://leetcode.com/problems/maximum-total-reward-using-operations-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3181_MaximumTotalRewardUsingOperationsIiTest {

    private final Solution3181_MaximumTotalRewardUsingOperationsIi solution = new Solution3181_MaximumTotalRewardUsingOperationsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rewardValues = [1,1,3,3]
        // Output: 4
        int[] rewardValues = new int[]{1, 1, 3, 3};
        int expected = 4;

        int actual = solution.maxTotalReward(rewardValues);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rewardValues = [1,6,4,3,2]
        // Output: 11
        int[] rewardValues = new int[]{1, 6, 4, 3, 2};
        int expected = 11;

        int actual = solution.maxTotalReward(rewardValues);

        assertEquals(expected, actual);
    }
}
