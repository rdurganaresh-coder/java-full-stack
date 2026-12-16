package leetcode.strings.lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2}.
 * Problem: Check if Binary String Has at Most One Segment of Ones - https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2Test {

    private final Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2 solution = new Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1001"
        // Output: false
        String s = "1001";
        boolean expected = false;

        boolean actual = solution.checkOnesSegment(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "110"
        // Output: true
        String s = "110";
        boolean expected = true;

        boolean actual = solution.checkOnesSegment(s);

        assertEquals(expected, actual);
    }
}
