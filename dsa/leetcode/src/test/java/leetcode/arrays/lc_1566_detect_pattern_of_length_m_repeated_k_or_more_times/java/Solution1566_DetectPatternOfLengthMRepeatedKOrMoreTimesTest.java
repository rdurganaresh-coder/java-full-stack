package leetcode.arrays.lc_1566_detect_pattern_of_length_m_repeated_k_or_more_times.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes}.
 * Problem: Detect Pattern of Length M Repeated K or More Times - https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimesTest {

    private final Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes solution = new Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,4,4,4,4], m = 1, k = 3
        // Output: true
        int[] a = new int[]{1, 2, 4, 4, 4, 4};
        int m = 1;
        int k = 3;
        boolean expected = true;

        boolean actual = solution.containsPattern(a, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,1,2,1,1,1,3], m = 2, k = 2
        // Output: true
        int[] a = new int[]{1, 2, 1, 2, 1, 1, 1, 3};
        int m = 2;
        int k = 2;
        boolean expected = true;

        boolean actual = solution.containsPattern(a, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,1,2,1,3], m = 2, k = 3
        // Output: false
        int[] a = new int[]{1, 2, 1, 2, 1, 3};
        int m = 2;
        int k = 3;
        boolean expected = false;

        boolean actual = solution.containsPattern(a, m, k);

        assertEquals(expected, actual);
    }
}
