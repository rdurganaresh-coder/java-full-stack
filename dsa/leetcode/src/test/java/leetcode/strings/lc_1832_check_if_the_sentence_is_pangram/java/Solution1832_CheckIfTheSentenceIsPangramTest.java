package leetcode.strings.lc_1832_check_if_the_sentence_is_pangram.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1832_CheckIfTheSentenceIsPangram}.
 * Problem: Check if the Sentence Is Pangram - https://leetcode.com/problems/check-if-the-sentence-is-pangram/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1832_CheckIfTheSentenceIsPangramTest {

    private final Solution1832_CheckIfTheSentenceIsPangram solution = new Solution1832_CheckIfTheSentenceIsPangram();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "thequickbrownfoxjumpsoverthelazydog"
        // Output: true
        String sentence = "thequickbrownfoxjumpsoverthelazydog";
        boolean expected = true;

        boolean actual = solution.checkIfPangram(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "leetcode"
        // Output: false
        String sentence = "leetcode";
        boolean expected = false;

        boolean actual = solution.checkIfPangram(sentence);

        assertEquals(expected, actual);
    }
}
