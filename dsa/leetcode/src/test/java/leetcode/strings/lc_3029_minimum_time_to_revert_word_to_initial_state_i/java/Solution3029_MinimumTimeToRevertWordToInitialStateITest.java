package leetcode.strings.lc_3029_minimum_time_to_revert_word_to_initial_state_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3029_MinimumTimeToRevertWordToInitialStateI}.
 * Problem: Minimum Time to Revert Word to Initial State I - https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3029_MinimumTimeToRevertWordToInitialStateITest {

    private final Solution3029_MinimumTimeToRevertWordToInitialStateI solution = new Solution3029_MinimumTimeToRevertWordToInitialStateI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abacaba", k = 3
        // Output: 2
        String word = "abacaba";
        int k = 3;
        int expected = 2;

        int actual = solution.minimumTimeToInitialState(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "abacaba", k = 4
        // Output: 1
        String word = "abacaba";
        int k = 4;
        int expected = 1;

        int actual = solution.minimumTimeToInitialState(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "abcbabcd", k = 2
        // Output: 4
        String word = "abcbabcd";
        int k = 2;
        int expected = 4;

        int actual = solution.minimumTimeToInitialState(word, k);

        assertEquals(expected, actual);
    }
}
