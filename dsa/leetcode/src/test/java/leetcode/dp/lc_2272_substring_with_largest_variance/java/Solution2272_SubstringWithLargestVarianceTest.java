package leetcode.dp.lc_2272_substring_with_largest_variance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2272_SubstringWithLargestVariance}.
 * Problem: Substring With Largest Variance - https://leetcode.com/problems/substring-with-largest-variance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2272_SubstringWithLargestVarianceTest {

    private final Solution2272_SubstringWithLargestVariance solution = new Solution2272_SubstringWithLargestVariance();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aababbb"
        // Output: 3
        String s = "aababbb";
        int expected = 3;

        int actual = solution.largestVariance(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde"
        // Output: 0
        String s = "abcde";
        int expected = 0;

        int actual = solution.largestVariance(s);

        assertEquals(expected, actual);
    }
}
