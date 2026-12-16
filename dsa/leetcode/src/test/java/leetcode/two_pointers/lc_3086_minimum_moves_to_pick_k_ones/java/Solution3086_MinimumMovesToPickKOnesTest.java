package leetcode.two_pointers.lc_3086_minimum_moves_to_pick_k_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3086_MinimumMovesToPickKOnes}.
 * Problem: Minimum Moves to Pick K Ones - https://leetcode.com/problems/minimum-moves-to-pick-k-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3086_MinimumMovesToPickKOnesTest {

    private final Solution3086_MinimumMovesToPickKOnes solution = new Solution3086_MinimumMovesToPickKOnes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1
        // Output: 3
        int[] nums = new int[]{1, 1, 0, 0, 0, 1, 1, 0, 0, 1};
        int k = 3;
        int maxChanges = 1;
        long expected = 3L;

        long actual = solution.minimumMoves(nums, k, maxChanges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0,0], k = 2, maxChanges = 3
        // Output: 4
        int[] nums = new int[]{0, 0, 0, 0};
        int k = 2;
        int maxChanges = 3;
        long expected = 4L;

        long actual = solution.minimumMoves(nums, k, maxChanges);

        assertEquals(expected, actual);
    }
}
