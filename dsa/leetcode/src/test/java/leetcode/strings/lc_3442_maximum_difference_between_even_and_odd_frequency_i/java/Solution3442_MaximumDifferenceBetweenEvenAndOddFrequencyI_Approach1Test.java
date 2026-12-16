package leetcode.strings.lc_3442_maximum_difference_between_even_and_odd_frequency_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1}.
 * Problem: Maximum Difference Between Even and Odd Frequency I - https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1Test {

    private final Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1 solution = new Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaaaabbc"
        // Output: 3
        String s = "aaaaabbc";
        int expected = 3;

        int actual = solution.maxDifference(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcabcab"
        // Output: 1
        String s = "abcabcab";
        int expected = 1;

        int actual = solution.maxDifference(s);

        assertEquals(expected, actual);
    }
}
