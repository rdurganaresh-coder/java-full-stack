package leetcode.strings.lc_2937_make_three_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2937_MakeThreeStringsEqual_Approach2}.
 * Problem: Make Three Strings Equal - https://leetcode.com/problems/make-three-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2937_MakeThreeStringsEqual_Approach2Test {

    private final Solution2937_MakeThreeStringsEqual_Approach2 solution = new Solution2937_MakeThreeStringsEqual_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "abc", s2 = "abb", s3 = "ab"
        // Output: 2
        String s1 = "abc";
        String s2 = "abb";
        String s3 = "ab";
        int expected = 2;

        int actual = solution.findMinimumOperations(s1, s2, s3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "dac", s2 = "bac", s3 = "cac"
        // Output: -1
        String s1 = "dac";
        String s2 = "bac";
        String s3 = "cac";
        int expected = -1;

        int actual = solution.findMinimumOperations(s1, s2, s3);

        assertEquals(expected, actual);
    }
}
