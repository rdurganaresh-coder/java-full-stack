package leetcode.dp.lc_3320_count_the_number_of_winning_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3320_CountTheNumberOfWinningSequences}.
 * Problem: Count The Number of Winning Sequences - https://leetcode.com/problems/count-the-number-of-winning-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3320_CountTheNumberOfWinningSequencesTest {

    private final Solution3320_CountTheNumberOfWinningSequences solution = new Solution3320_CountTheNumberOfWinningSequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "FFF"
        // Output: 3
        String s = "FFF";
        int expected = 3;

        int actual = solution.countWinningSequences(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "FWEFW"
        // Output: 18
        String s = "FWEFW";
        int expected = 18;

        int actual = solution.countWinningSequences(s);

        assertEquals(expected, actual);
    }
}
