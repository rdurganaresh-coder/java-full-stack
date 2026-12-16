package leetcode.strings.lc_3137_minimum_number_of_operations_to_make_word_k_periodic.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic}.
 * Problem: Minimum Number of Operations to Make Word K-Periodic - https://leetcode.com/problems/minimum-number-of-operations-to-make-word-k-periodic/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodicTest {

    private final Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic solution = new Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "leetcodeleet", k = 4
        // Output: 1
        String word = "leetcodeleet";
        int k = 4;
        int expected = 1;

        int actual = solution.minimumOperationsToMakeKPeriodic(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "leetcoleet", k = 2
        // Output: 3
        String word = "leetcoleet";
        int k = 2;
        int expected = 3;

        int actual = solution.minimumOperationsToMakeKPeriodic(word, k);

        assertEquals(expected, actual);
    }
}
