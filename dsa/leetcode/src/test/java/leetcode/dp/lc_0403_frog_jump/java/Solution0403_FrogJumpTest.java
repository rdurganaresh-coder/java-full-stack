package leetcode.dp.lc_0403_frog_jump.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0403_FrogJump}.
 * Problem: Frog Jump - https://leetcode.com/problems/frog-jump/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0403_FrogJumpTest {

    private final Solution0403_FrogJump solution = new Solution0403_FrogJump();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [0,1,3,5,6,8,12,17]
        // Output: true
        int[] stones = new int[]{0, 1, 3, 5, 6, 8, 12, 17};
        boolean expected = true;

        boolean actual = solution.canCross(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [0,1,2,3,4,8,9,11]
        // Output: false
        int[] stones = new int[]{0, 1, 2, 3, 4, 8, 9, 11};
        boolean expected = false;

        boolean actual = solution.canCross(stones);

        assertEquals(expected, actual);
    }
}
