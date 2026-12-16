package leetcode.binary_search.lc_2498_frog_jump_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2498_FrogJumpIi}.
 * Problem: Frog Jump II - https://leetcode.com/problems/frog-jump-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2498_FrogJumpIiTest {

    private final Solution2498_FrogJumpIi solution = new Solution2498_FrogJumpIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [0,2,5,6,7]
        // Output: 5
        int[] stones = new int[]{0, 2, 5, 6, 7};
        int expected = 5;

        int actual = solution.maxJump(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [0,3,9]
        // Output: 9
        int[] stones = new int[]{0, 3, 9};
        int expected = 9;

        int actual = solution.maxJump(stones);

        assertEquals(expected, actual);
    }
}
