package leetcode.strings.lc_2114_maximum_number_of_words_found_in_sentences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2114_MaximumNumberOfWordsFoundInSentences}.
 * Problem: Maximum Number of Words Found in Sentences - https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2114_MaximumNumberOfWordsFoundInSentencesTest {

    private final Solution2114_MaximumNumberOfWordsFoundInSentences solution = new Solution2114_MaximumNumberOfWordsFoundInSentences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentences = ["alice and bob love leetcode", "i think so too", "this is great thanks very much"]
        // Output: 6
        String[] sentences = new String[]{"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
        int expected = 6;

        int actual = solution.mostWordsFound(sentences);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentences = ["please wait", "continue to fight", "continue to win"]
        // Output: 3
        String[] sentences = new String[]{"please wait", "continue to fight", "continue to win"};
        int expected = 3;

        int actual = solution.mostWordsFound(sentences);

        assertEquals(expected, actual);
    }
}
