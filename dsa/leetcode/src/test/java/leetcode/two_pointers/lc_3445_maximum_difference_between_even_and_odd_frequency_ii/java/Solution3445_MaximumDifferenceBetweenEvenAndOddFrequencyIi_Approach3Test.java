package leetcode.two_pointers.lc_3445_maximum_difference_between_even_and_odd_frequency_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3}.
 * Problem: Maximum Difference Between Even and Odd Frequency II - https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3Test {

    private final Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3 solution = new Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "12233", k = 4
        // Output: -1
        String s = "12233";
        int k = 4;
        int expected = -1;

        int actual = solution.maxDifference(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1122211", k = 3
        // Output: 1
        String s = "1122211";
        int k = 3;
        int expected = 1;

        int actual = solution.maxDifference(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "110", k = 3
        // Output: -1
        String s = "110";
        int k = 3;
        int expected = -1;

        int actual = solution.maxDifference(s, k);

        assertEquals(expected, actual);
    }
}
