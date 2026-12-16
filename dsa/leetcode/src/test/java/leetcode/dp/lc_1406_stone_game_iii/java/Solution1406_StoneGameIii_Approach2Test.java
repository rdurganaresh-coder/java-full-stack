package leetcode.dp.lc_1406_stone_game_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1406_StoneGameIii_Approach2}.
 * Problem: Stone Game III - https://leetcode.com/problems/stone-game-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1406_StoneGameIii_Approach2Test {

    private final Solution1406_StoneGameIii_Approach2 solution = new Solution1406_StoneGameIii_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stoneValue = [1,2,3,7]
        // Output: "Bob"
        int[] stoneValue = new int[]{1, 2, 3, 7};
        String expected = "Bob";

        String actual = solution.stoneGameIII(stoneValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stoneValue = [1,2,3,-9]
        // Output: "Alice"
        int[] stoneValue = new int[]{1, 2, 3, -9};
        String expected = "Alice";

        String actual = solution.stoneGameIII(stoneValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stoneValue = [1,2,3,6]
        // Output: "Tie"
        int[] stoneValue = new int[]{1, 2, 3, 6};
        String expected = "Tie";

        String actual = solution.stoneGameIII(stoneValue);

        assertEquals(expected, actual);
    }
}
