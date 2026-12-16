package leetcode.dp.lc_2338_count_the_number_of_ideal_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2338_CountTheNumberOfIdealArrays_Approach3}.
 * Problem: Count the Number of Ideal Arrays - https://leetcode.com/problems/count-the-number-of-ideal-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2338_CountTheNumberOfIdealArrays_Approach3Test {

    private final Solution2338_CountTheNumberOfIdealArrays_Approach3 solution = new Solution2338_CountTheNumberOfIdealArrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, maxValue = 5
        // Output: 10
        int n = 2;
        int maxValue = 5;
        int expected = 10;

        int actual = solution.idealArrays(n, maxValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, maxValue = 3
        // Output: 11
        int n = 5;
        int maxValue = 3;
        int expected = 11;

        int actual = solution.idealArrays(n, maxValue);

        assertEquals(expected, actual);
    }
}
