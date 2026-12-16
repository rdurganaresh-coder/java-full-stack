package leetcode.two_pointers.lc_1813_sentence_similarity_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1813_SentenceSimilarityIii_Approach1}.
 * Problem: Sentence Similarity III - https://leetcode.com/problems/sentence-similarity-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1813_SentenceSimilarityIii_Approach1Test {

    private final Solution1813_SentenceSimilarityIii_Approach1 solution = new Solution1813_SentenceSimilarityIii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence1 = "My name is Haley", sentence2 = "My Haley"
        // Output: true
        String s1 = "My name is Haley";
        String s2 = "My Haley";
        boolean expected = true;

        boolean actual = solution.areSentencesSimilar(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence1 = "of", sentence2 = "A lot of words"
        // Output: false
        String s1 = "of";
        String s2 = "A lot of words";
        boolean expected = false;

        boolean actual = solution.areSentencesSimilar(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sentence1 = "Eating right now", sentence2 = "Eating"
        // Output: true
        String s1 = "Eating right now";
        String s2 = "Eating";
        boolean expected = true;

        boolean actual = solution.areSentencesSimilar(s1, s2);

        assertEquals(expected, actual);
    }
}
