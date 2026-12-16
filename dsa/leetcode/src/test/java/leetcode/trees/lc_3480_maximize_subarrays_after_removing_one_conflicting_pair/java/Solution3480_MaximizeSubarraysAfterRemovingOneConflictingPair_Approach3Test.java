package leetcode.trees.lc_3480_maximize_subarrays_after_removing_one_conflicting_pair.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3}.
 * Problem: Maximize Subarrays After Removing One Conflicting Pair - https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3Test {

    private final Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3 solution = new Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, conflictingPairs = [[2,3],[1,4]]
        // Output: 9
        int n = 4;
        int[][] conflictingPairs = new int[][]{{2, 3}, {1, 4}};
        long expected = 9L;

        long actual = solution.maxSubarrays(n, conflictingPairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, conflictingPairs = [[1,2],[2,5],[3,5]]
        // Output: 12
        int n = 5;
        int[][] conflictingPairs = new int[][]{{1, 2}, {2, 5}, {3, 5}};
        long expected = 12L;

        long actual = solution.maxSubarrays(n, conflictingPairs);

        assertEquals(expected, actual);
    }
}
