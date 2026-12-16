package leetcode.binary_search.lc_2555_maximize_win_from_two_segments.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2555_MaximizeWinFromTwoSegments_Approach2}.
 * Problem: Maximize Win From Two Segments - https://leetcode.com/problems/maximize-win-from-two-segments/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2555_MaximizeWinFromTwoSegments_Approach2Test {

    private final Solution2555_MaximizeWinFromTwoSegments_Approach2 solution = new Solution2555_MaximizeWinFromTwoSegments_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prizePositions = [1,1,2,2,3,3,5], k = 2
        // Output: 7
        int[] prizePositions = new int[]{1, 1, 2, 2, 3, 3, 5};
        int k = 2;
        int expected = 7;

        int actual = solution.maximizeWin(prizePositions, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prizePositions = [1,2,3,4], k = 0
        // Output: 2
        int[] prizePositions = new int[]{1, 2, 3, 4};
        int k = 0;
        int expected = 2;

        int actual = solution.maximizeWin(prizePositions, k);

        assertEquals(expected, actual);
    }
}
