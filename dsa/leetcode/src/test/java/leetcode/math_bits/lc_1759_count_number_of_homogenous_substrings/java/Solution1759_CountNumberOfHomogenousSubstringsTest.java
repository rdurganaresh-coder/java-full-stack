package leetcode.math_bits.lc_1759_count_number_of_homogenous_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1759_CountNumberOfHomogenousSubstrings}.
 * Problem: Count Number of Homogenous Substrings - https://leetcode.com/problems/count-number-of-homogenous-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1759_CountNumberOfHomogenousSubstringsTest {

    private final Solution1759_CountNumberOfHomogenousSubstrings solution = new Solution1759_CountNumberOfHomogenousSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abbcccaa"
        // Output: 13
        String s = "abbcccaa";
        int expected = 13;

        int actual = solution.countHomogenous(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "xy"
        // Output: 2
        String s = "xy";
        int expected = 2;

        int actual = solution.countHomogenous(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zzzzz"
        // Output: 15
        String s = "zzzzz";
        int expected = 15;

        int actual = solution.countHomogenous(s);

        assertEquals(expected, actual);
    }
}
