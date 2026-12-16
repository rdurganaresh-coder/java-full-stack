package leetcode.dp.lc_1884_egg_drop_with_2_eggs_and_n_floors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1884_EggDropWith2EggsAndNFloors}.
 * Problem: Egg Drop With 2 Eggs and N Floors - https://leetcode.com/problems/egg-drop-with-2-eggs-and-n-floors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1884_EggDropWith2EggsAndNFloorsTest {

    private final Solution1884_EggDropWith2EggsAndNFloors solution = new Solution1884_EggDropWith2EggsAndNFloors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 2
        int n = 2;
        int expected = 2;

        int actual = solution.twoEggDrop(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 100
        // Output: 14
        int n = 100;
        int expected = 14;

        int actual = solution.twoEggDrop(n);

        assertEquals(expected, actual);
    }
}
