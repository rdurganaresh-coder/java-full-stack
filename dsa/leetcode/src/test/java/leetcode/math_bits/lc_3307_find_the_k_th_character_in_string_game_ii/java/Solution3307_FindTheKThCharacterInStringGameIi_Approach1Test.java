package leetcode.math_bits.lc_3307_find_the_k_th_character_in_string_game_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3307_FindTheKThCharacterInStringGameIi_Approach1}.
 * Problem: Find the K-th Character in String Game II - https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3307_FindTheKThCharacterInStringGameIi_Approach1Test {

    private final Solution3307_FindTheKThCharacterInStringGameIi_Approach1 solution = new Solution3307_FindTheKThCharacterInStringGameIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 5, operations = [0,0,0]
        // Output: "a"
        long k = 5L;
        int[] operations = new int[]{0, 0, 0};
        char expected = 'a';

        char actual = solution.kthCharacter(k, operations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 10, operations = [0,1,0,1]
        // Output: "b"
        long k = 10L;
        int[] operations = new int[]{0, 1, 0, 1};
        char expected = 'b';

        char actual = solution.kthCharacter(k, operations);

        assertEquals(expected, actual);
    }
}
