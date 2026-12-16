package leetcode.strings.lc_2744_find_maximum_number_of_string_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2744_FindMaximumNumberOfStringPairs}.
 * Problem: Find Maximum Number of String Pairs - https://leetcode.com/problems/find-maximum-number-of-string-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2744_FindMaximumNumberOfStringPairsTest {

    private final Solution2744_FindMaximumNumberOfStringPairs solution = new Solution2744_FindMaximumNumberOfStringPairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["cd","ac","dc","ca","zz"]
        // Output: 2
        String[] words = new String[]{"cd", "ac", "dc", "ca", "zz"};
        int expected = 2;

        int actual = solution.maximumNumberOfStringPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["ab","ba","cc"]
        // Output: 1
        String[] words = new String[]{"ab", "ba", "cc"};
        int expected = 1;

        int actual = solution.maximumNumberOfStringPairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["aa","ab"]
        // Output: 0
        String[] words = new String[]{"aa", "ab"};
        int expected = 0;

        int actual = solution.maximumNumberOfStringPairs(words);

        assertEquals(expected, actual);
    }
}
