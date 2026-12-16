package leetcode.strings.lc_2085_count_common_words_with_one_occurrence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2085_CountCommonWordsWithOneOccurrence}.
 * Problem: Count Common Words With One Occurrence - https://leetcode.com/problems/count-common-words-with-one-occurrence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2085_CountCommonWordsWithOneOccurrenceTest {

    private final Solution2085_CountCommonWordsWithOneOccurrence solution = new Solution2085_CountCommonWordsWithOneOccurrence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words1 = ["leetcode","is","amazing","as","is"], words2 = ["amazing","leetcode","is"]
        // Output: 2
        String[] words1 = new String[]{"leetcode", "is", "amazing", "as", "is"};
        String[] words2 = new String[]{"amazing", "leetcode", "is"};
        int expected = 2;

        int actual = solution.countWords(words1, words2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words1 = ["b","bb","bbb"], words2 = ["a","aa","aaa"]
        // Output: 0
        String[] words1 = new String[]{"b", "bb", "bbb"};
        String[] words2 = new String[]{"a", "aa", "aaa"};
        int expected = 0;

        int actual = solution.countWords(words1, words2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words1 = ["a","ab"], words2 = ["a","a","a","ab"]
        // Output: 1
        String[] words1 = new String[]{"a", "ab"};
        String[] words2 = new String[]{"a", "a", "a", "ab"};
        int expected = 1;

        int actual = solution.countWords(words1, words2);

        assertEquals(expected, actual);
    }
}
