package leetcode.arrays.lc_2202_maximize_the_topmost_element_after_k_moves.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2202_MaximizeTheTopmostElementAfterKMoves}.
 * Problem: Maximize the Topmost Element After K Moves - https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2202_MaximizeTheTopmostElementAfterKMovesTest {

    private final Solution2202_MaximizeTheTopmostElementAfterKMoves solution = new Solution2202_MaximizeTheTopmostElementAfterKMoves();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,2,4,0,6], k = 4
        // Output: 5
        int[] nums = new int[]{5, 2, 2, 4, 0, 6};
        int k = 4;
        int expected = 5;

        int actual = solution.maximumTop(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2], k = 1
        // Output: -1
        int[] nums = new int[]{2};
        int k = 1;
        int expected = -1;

        int actual = solution.maximumTop(nums, k);

        assertEquals(expected, actual);
    }
}
