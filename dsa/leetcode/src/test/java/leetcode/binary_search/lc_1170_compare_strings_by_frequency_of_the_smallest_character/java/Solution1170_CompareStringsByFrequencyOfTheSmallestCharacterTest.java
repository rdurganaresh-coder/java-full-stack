package leetcode.binary_search.lc_1170_compare_strings_by_frequency_of_the_smallest_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter}.
 * Problem: Compare Strings by Frequency of the Smallest Character - https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1170_CompareStringsByFrequencyOfTheSmallestCharacterTest {

    private final Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter solution = new Solution1170_CompareStringsByFrequencyOfTheSmallestCharacter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = ["cbd"], words = ["zaaaz"]
        // Output: [1]
        String[] queries = new String[]{"cbd"};
        String[] words = new String[]{"zaaaz"};
        int[] expected = new int[]{1};

        int[] actual = solution.numSmallerByFrequency(queries, words);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = ["bbb","cc"], words = ["a","aa","aaa","aaaa"]
        // Output: [1,2]
        String[] queries = new String[]{"bbb", "cc"};
        String[] words = new String[]{"a", "aa", "aaa", "aaaa"};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.numSmallerByFrequency(queries, words);

        assertArrayEquals(expected, actual);
    }
}
