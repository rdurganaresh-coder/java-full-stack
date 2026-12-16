package leetcode.dp.lc_0691_stickers_to_spell_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0691_StickersToSpellWord_Approach2}.
 * Problem: Stickers to Spell Word - https://leetcode.com/problems/stickers-to-spell-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0691_StickersToSpellWord_Approach2Test {

    private final Solution0691_StickersToSpellWord_Approach2 solution = new Solution0691_StickersToSpellWord_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stickers = ["with","example","science"], target = "thehat"
        // Output: 3
        String[] stickers = new String[]{"with", "example", "science"};
        String target = "thehat";
        int expected = 3;

        int actual = solution.minStickers(stickers, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stickers = ["notice","possible"], target = "basicbasic"
        // Output: -1
        String[] stickers = new String[]{"notice", "possible"};
        String target = "basicbasic";
        int expected = -1;

        int actual = solution.minStickers(stickers, target);

        assertEquals(expected, actual);
    }
}
