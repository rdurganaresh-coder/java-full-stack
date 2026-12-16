package leetcode.math_bits.lc_2954_count_the_number_of_infection_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2954_CountTheNumberOfInfectionSequences}.
 * Problem: Count the Number of Infection Sequences - https://leetcode.com/problems/count-the-number-of-infection-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2954_CountTheNumberOfInfectionSequencesTest {

    private final Solution2954_CountTheNumberOfInfectionSequences solution = new Solution2954_CountTheNumberOfInfectionSequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, sick = [0,4]
        // Output: 4
        int n = 5;
        int[] sick = new int[]{0, 4};
        int expected = 4;

        int actual = solution.numberOfSequence(n, sick);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, sick = [1]
        // Output: 3
        int n = 4;
        int[] sick = new int[]{1};
        int expected = 3;

        int actual = solution.numberOfSequence(n, sick);

        assertEquals(expected, actual);
    }
}
