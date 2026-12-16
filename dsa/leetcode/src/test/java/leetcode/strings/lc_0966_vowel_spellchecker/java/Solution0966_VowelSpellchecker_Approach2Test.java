package leetcode.strings.lc_0966_vowel_spellchecker.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0966_VowelSpellchecker_Approach2}.
 * Problem: Vowel Spellchecker - https://leetcode.com/problems/vowel-spellchecker/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0966_VowelSpellchecker_Approach2Test {

    private final Solution0966_VowelSpellchecker_Approach2 solution = new Solution0966_VowelSpellchecker_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  wordlist = ["KiTe","kite","hare","Hare"], queries = ["kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"]
        // Output: ["kite","KiTe","KiTe","Hare","hare","","","KiTe","","KiTe"]
        String[] wordlist = new String[]{"KiTe", "kite", "hare", "Hare"};
        String[] queries = new String[]{"kite", "Kite", "KiTe", "Hare", "HARE", "Hear", "hear", "keti", "keet", "keto"};
        String[] expected = new String[]{"kite", "KiTe", "KiTe", "Hare", "hare", "", "", "KiTe", "", "KiTe"};

        String[] actual = solution.spellchecker(wordlist, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  wordlist = ["yellow"], queries = ["YellOw"]
        // Output: ["yellow"]
        String[] wordlist = new String[]{"yellow"};
        String[] queries = new String[]{"YellOw"};
        String[] expected = new String[]{"yellow"};

        String[] actual = solution.spellchecker(wordlist, queries);

        assertArrayEquals(expected, actual);
    }
}
