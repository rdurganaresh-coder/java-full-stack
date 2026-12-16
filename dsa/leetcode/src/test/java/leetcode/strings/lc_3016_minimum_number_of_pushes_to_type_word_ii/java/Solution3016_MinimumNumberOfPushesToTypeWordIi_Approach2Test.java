package leetcode.strings.lc_3016_minimum_number_of_pushes_to_type_word_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2}.
 * Problem: Minimum Number of Pushes to Type Word II - https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2Test {

    private final Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2 solution = new Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2();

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
        // Input:  word = "xyzxyzxyzxyz"
        // Output: 12
        String word = "xyzxyzxyzxyz";
        int expected = 12;

        int actual = solution.minimumPushes(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "aabbccddeeffgghhiiiiii"
        // Output: 24
        String word = "aabbccddeeffgghhiiiiii";
        int expected = 24;

        int actual = solution.minimumPushes(word);

        assertEquals(expected, actual);
    }
}
