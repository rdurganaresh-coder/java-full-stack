package leetcode.dp.lc_2746_decremental_string_concatenation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2746_DecrementalStringConcatenation}.
 * Problem: Decremental String Concatenation - https://leetcode.com/problems/decremental-string-concatenation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2746_DecrementalStringConcatenationTest {

    private final Solution2746_DecrementalStringConcatenation solution = new Solution2746_DecrementalStringConcatenation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["aa","ab","bc"]
        // Output: 4
        String[] words = new String[]{"aa", "ab", "bc"};
        int expected = 4;

        int actual = solution.minimizeConcatenatedLength(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["ab","b"]
        // Output: 2
        String[] words = new String[]{"ab", "b"};
        int expected = 2;

        int actual = solution.minimizeConcatenatedLength(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["aaa","c","aba"]
        // Output: 6
        String[] words = new String[]{"aaa", "c", "aba"};
        int expected = 6;

        int actual = solution.minimizeConcatenatedLength(words);

        assertEquals(expected, actual);
    }
}
