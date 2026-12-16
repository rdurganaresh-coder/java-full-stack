package leetcode.math_bits.lc_3014_minimum_number_of_pushes_to_type_word_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1}.
 * Problem: Minimum Number of Pushes to Type Word I - https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1Test {

    private final Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1 solution = new Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abcde"
        // Output: 5
        String word = "abcde";
        int expected = 5;

        int actual = solution.minimumPushes(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "xycdefghij"
        // Output: 12
        String word = "xycdefghij";
        int expected = 12;

        int actual = solution.minimumPushes(word);

        assertEquals(expected, actual);
    }
}
