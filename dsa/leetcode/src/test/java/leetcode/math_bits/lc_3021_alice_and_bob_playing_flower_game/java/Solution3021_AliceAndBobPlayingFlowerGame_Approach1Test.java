package leetcode.math_bits.lc_3021_alice_and_bob_playing_flower_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3021_AliceAndBobPlayingFlowerGame_Approach1}.
 * Problem: Alice and Bob Playing Flower Game - https://leetcode.com/problems/alice-and-bob-playing-flower-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3021_AliceAndBobPlayingFlowerGame_Approach1Test {

    private final Solution3021_AliceAndBobPlayingFlowerGame_Approach1 solution = new Solution3021_AliceAndBobPlayingFlowerGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, m = 2
        // Output: 3
        int n = 3;
        int m = 2;
        long expected = 3L;

        long actual = solution.flowerGame(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, m = 1
        // Output: 0
        int n = 1;
        int m = 1;
        long expected = 0L;

        long actual = solution.flowerGame(n, m);

        assertEquals(expected, actual);
    }
}
