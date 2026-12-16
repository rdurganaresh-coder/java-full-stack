package leetcode.math_bits.lc_2135_count_words_obtained_after_adding_a_letter.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2135_CountWordsObtainedAfterAddingALetter}.
 * Problem: Count Words Obtained After Adding a Letter - https://leetcode.com/problems/count-words-obtained-after-adding-a-letter/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2135_CountWordsObtainedAfterAddingALetterTest {

    private final Solution2135_CountWordsObtainedAfterAddingALetter solution = new Solution2135_CountWordsObtainedAfterAddingALetter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startWords = ["ant","act","tack"], targetWords = ["tack","act","acti"]
        // Output: 2
        String[] startWords = new String[]{"ant", "act", "tack"};
        String[] targetWords = new String[]{"tack", "act", "acti"};
        int expected = 2;

        int actual = solution.wordCount(startWords, targetWords);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startWords = ["ab","a"], targetWords = ["abc","abcd"]
        // Output: 1
        String[] startWords = new String[]{"ab", "a"};
        String[] targetWords = new String[]{"abc", "abcd"};
        int expected = 1;

        int actual = solution.wordCount(startWords, targetWords);

        assertEquals(expected, actual);
    }
}
