package leetcode.math_bits.lc_3304_find_the_k_th_character_in_string_game_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3304_FindTheKThCharacterInStringGameI_Approach2}.
 * Problem: Find the K-th Character in String Game I - https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3304_FindTheKThCharacterInStringGameI_Approach2Test {

    private final Solution3304_FindTheKThCharacterInStringGameI_Approach2 solution = new Solution3304_FindTheKThCharacterInStringGameI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 5
        // Output: "b"
        int k = 5;
        char expected = 'b';

        char actual = solution.findKthCharacter(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 10
        // Output: "c"
        int k = 10;
        char expected = 'c';

        char actual = solution.findKthCharacter(k);

        assertEquals(expected, actual);
    }
}
