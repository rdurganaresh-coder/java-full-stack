package leetcode.arrays.lc_2145_count_the_hidden_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2145_CountTheHiddenSequences_Approach3}.
 * Problem: Count the Hidden Sequences - https://leetcode.com/problems/count-the-hidden-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2145_CountTheHiddenSequences_Approach3Test {

    private final Solution2145_CountTheHiddenSequences_Approach3 solution = new Solution2145_CountTheHiddenSequences_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  differences = [1,-3,4], lower = 1, upper = 6
        // Output: 2
        int[] differences = new int[]{1, -3, 4};
        int lower = 1;
        int upper = 6;
        int expected = 2;

        int actual = solution.numberOfArrays(differences, lower, upper);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  differences = [3,-4,5,1,-2], lower = -4, upper = 5
        // Output: 4
        int[] differences = new int[]{3, -4, 5, 1, -2};
        int lower = -4;
        int upper = 5;
        int expected = 4;

        int actual = solution.numberOfArrays(differences, lower, upper);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  differences = [4,-7,2], lower = 3, upper = 6
        // Output: 0
        int[] differences = new int[]{4, -7, 2};
        int lower = 3;
        int upper = 6;
        int expected = 0;

        int actual = solution.numberOfArrays(differences, lower, upper);

        assertEquals(expected, actual);
    }
}
