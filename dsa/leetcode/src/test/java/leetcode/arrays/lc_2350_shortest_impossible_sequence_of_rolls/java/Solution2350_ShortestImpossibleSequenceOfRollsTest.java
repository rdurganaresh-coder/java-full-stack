package leetcode.arrays.lc_2350_shortest_impossible_sequence_of_rolls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2350_ShortestImpossibleSequenceOfRolls}.
 * Problem: Shortest Impossible Sequence of Rolls - https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2350_ShortestImpossibleSequenceOfRollsTest {

    private final Solution2350_ShortestImpossibleSequenceOfRolls solution = new Solution2350_ShortestImpossibleSequenceOfRolls();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rolls = [4,2,1,2,3,3,2,4,1], k = 4
        // Output: 3
        int[] rolls = new int[]{4, 2, 1, 2, 3, 3, 2, 4, 1};
        int k = 4;
        int expected = 3;

        int actual = solution.shortestSequence(rolls, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rolls = [1,1,2,2], k = 2
        // Output: 2
        int[] rolls = new int[]{1, 1, 2, 2};
        int k = 2;
        int expected = 2;

        int actual = solution.shortestSequence(rolls, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rolls = [1,1,3,2,2,2,3,3], k = 4
        // Output: 1
        int[] rolls = new int[]{1, 1, 3, 2, 2, 2, 3, 3};
        int k = 4;
        int expected = 1;

        int actual = solution.shortestSequence(rolls, k);

        assertEquals(expected, actual);
    }
}
