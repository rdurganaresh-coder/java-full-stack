package leetcode.strings.lc_0824_goat_latin.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0824_GoatLatin}.
 * Problem: Goat Latin - https://leetcode.com/problems/goat-latin/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0824_GoatLatinTest {

    private final Solution0824_GoatLatin solution = new Solution0824_GoatLatin();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "I speak Goat Latin"
        // Output: "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
        String sentence = "I speak Goat Latin";
        String expected = "Imaa peaksmaaa oatGmaaaa atinLmaaaaa";

        String actual = solution.toGoatLatin(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "The quick brown fox jumped over the lazy dog"
        // Output: "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa"
        String sentence = "The quick brown fox jumped over the lazy dog";
        String expected = "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa";

        String actual = solution.toGoatLatin(sentence);

        assertEquals(expected, actual);
    }
}
