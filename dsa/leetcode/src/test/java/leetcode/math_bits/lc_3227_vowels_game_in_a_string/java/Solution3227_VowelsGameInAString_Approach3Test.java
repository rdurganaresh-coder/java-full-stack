package leetcode.math_bits.lc_3227_vowels_game_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3227_VowelsGameInAString_Approach3}.
 * Problem: Vowels Game in a String - https://leetcode.com/problems/vowels-game-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3227_VowelsGameInAString_Approach3Test {

    private final Solution3227_VowelsGameInAString_Approach3 solution = new Solution3227_VowelsGameInAString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcoder"
        // Output: true
        String s = "leetcoder";
        boolean expected = true;

        boolean actual = solution.doesAliceWin(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bbcd"
        // Output: false
        String s = "bbcd";
        boolean expected = false;

        boolean actual = solution.doesAliceWin(s);

        assertEquals(expected, actual);
    }
}
