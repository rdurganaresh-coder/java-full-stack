package leetcode.strings.lc_1859_sorting_the_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1859_SortingTheSentence}.
 * Problem: Sorting the Sentence - https://leetcode.com/problems/sorting-the-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1859_SortingTheSentenceTest {

    private final Solution1859_SortingTheSentence solution = new Solution1859_SortingTheSentence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "is2 sentence4 This1 a3"
        // Output: "This is a sentence"
        String s = "is2 sentence4 This1 a3";
        String expected = "This is a sentence";

        String actual = solution.sortSentence(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "Myself2 Me1 I4 and3"
        // Output: "Me Myself and I"
        String s = "Myself2 Me1 I4 and3";
        String expected = "Me Myself and I";

        String actual = solution.sortSentence(s);

        assertEquals(expected, actual);
    }
}
