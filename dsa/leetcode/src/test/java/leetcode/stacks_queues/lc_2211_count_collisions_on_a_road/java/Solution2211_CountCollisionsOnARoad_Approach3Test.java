package leetcode.stacks_queues.lc_2211_count_collisions_on_a_road.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2211_CountCollisionsOnARoad_Approach3}.
 * Problem: Count Collisions on a Road - https://leetcode.com/problems/count-collisions-on-a-road/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2211_CountCollisionsOnARoad_Approach3Test {

    private final Solution2211_CountCollisionsOnARoad_Approach3 solution = new Solution2211_CountCollisionsOnARoad_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  directions = "RLRSLL"
        // Output: 5
        String D = "RLRSLL";
        int expected = 5;

        int actual = solution.countCollisions(D);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  directions = "LLRR"
        // Output: 0
        String D = "LLRR";
        int expected = 0;

        int actual = solution.countCollisions(D);

        assertEquals(expected, actual);
    }
}
