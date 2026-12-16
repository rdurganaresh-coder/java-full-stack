package leetcode.dp.lc_2318_number_of_distinct_roll_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2318_NumberOfDistinctRollSequences}.
 * Problem: Number of Distinct Roll Sequences - https://leetcode.com/problems/number-of-distinct-roll-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2318_NumberOfDistinctRollSequencesTest {

    private final Solution2318_NumberOfDistinctRollSequences solution = new Solution2318_NumberOfDistinctRollSequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 184
        int n = 4;
        int expected = 184;

        int actual = solution.distinctSequences(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 22
        int n = 2;
        int expected = 22;

        int actual = solution.distinctSequences(n);

        assertEquals(expected, actual);
    }
}
