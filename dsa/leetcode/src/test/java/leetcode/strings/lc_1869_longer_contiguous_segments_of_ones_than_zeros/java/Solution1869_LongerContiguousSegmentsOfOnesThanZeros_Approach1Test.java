package leetcode.strings.lc_1869_longer_contiguous_segments_of_ones_than_zeros.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1}.
 * Problem: Longer Contiguous Segments of Ones than Zeros - https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1Test {

    private final Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1 solution = new Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1101"
        // Output: true
        String s = "1101";
        boolean expected = true;

        boolean actual = solution.checkZeroOnes(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "111000"
        // Output: false
        String s = "111000";
        boolean expected = false;

        boolean actual = solution.checkZeroOnes(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "110100010"
        // Output: false
        String s = "110100010";
        boolean expected = false;

        boolean actual = solution.checkZeroOnes(s);

        assertEquals(expected, actual);
    }
}
