package leetcode.trees.lc_0692_top_k_frequent_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0692_TopKFrequentWords}.
 * Problem: Top K Frequent Words - https://leetcode.com/problems/top-k-frequent-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0692_TopKFrequentWordsTest {

    private final Solution0692_TopKFrequentWords solution = new Solution0692_TopKFrequentWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["i","love","leetcode","i","love","coding"], k = 2
        // Output: ["i","love"]
        String[] words = new String[]{"i", "love", "leetcode", "i", "love", "coding"};
        int k = 2;
        List<String> expected = List.of("i", "love");

        List<String> actual = solution.topKFrequent(words, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["the","day","is","sunny","the","the","the","sunny","is","is"], k = 4
        // Output: ["the","is","sunny","day"]
        String[] words = new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"};
        int k = 4;
        List<String> expected = List.of("the", "is", "sunny", "day");

        List<String> actual = solution.topKFrequent(words, k);

        assertEquals(expected, actual);
    }
}
