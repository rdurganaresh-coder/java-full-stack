package leetcode.strings.lc_2490_circular_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2490_CircularSentence_Approach1}.
 * Problem: Circular Sentence - https://leetcode.com/problems/circular-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2490_CircularSentence_Approach1Test {

    private final Solution2490_CircularSentence_Approach1 solution = new Solution2490_CircularSentence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "leetcode exercises sound delightful"
        // Output: true
        String sentence = "leetcode exercises sound delightful";
        boolean expected = true;

        boolean actual = solution.isCircularSentence(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "eetcode"
        // Output: true
        String sentence = "eetcode";
        boolean expected = true;

        boolean actual = solution.isCircularSentence(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sentence = "Leetcode is cool"
        // Output: false
        String sentence = "Leetcode is cool";
        boolean expected = false;

        boolean actual = solution.isCircularSentence(sentence);

        assertEquals(expected, actual);
    }
}
