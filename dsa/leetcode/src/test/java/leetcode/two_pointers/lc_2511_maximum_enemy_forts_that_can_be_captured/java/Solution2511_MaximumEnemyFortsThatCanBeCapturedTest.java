package leetcode.two_pointers.lc_2511_maximum_enemy_forts_that_can_be_captured.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2511_MaximumEnemyFortsThatCanBeCaptured}.
 * Problem: Maximum Enemy Forts That Can Be Captured - https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2511_MaximumEnemyFortsThatCanBeCapturedTest {

    private final Solution2511_MaximumEnemyFortsThatCanBeCaptured solution = new Solution2511_MaximumEnemyFortsThatCanBeCaptured();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  forts = [1,0,0,-1,0,0,0,0,1]
        // Output: 4
        int[] forts = new int[]{1, 0, 0, -1, 0, 0, 0, 0, 1};
        int expected = 4;

        int actual = solution.captureForts(forts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  forts = [0,0,1,-1]
        // Output: 0
        int[] forts = new int[]{0, 0, 1, -1};
        int expected = 0;

        int actual = solution.captureForts(forts);

        assertEquals(expected, actual);
    }
}
