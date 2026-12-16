package leetcode.strings.lc_1781_sum_of_beauty_of_all_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1781_SumOfBeautyOfAllSubstrings}.
 * Problem: Sum of Beauty of All Substrings - https://leetcode.com/problems/sum-of-beauty-of-all-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1781_SumOfBeautyOfAllSubstringsTest {

    private final Solution1781_SumOfBeautyOfAllSubstrings solution = new Solution1781_SumOfBeautyOfAllSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabcb"
        // Output: 5
        String s = "aabcb";
        int expected = 5;

        int actual = solution.beautySum(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabcbaa"
        // Output: 17
        String s = "aabcbaa";
        int expected = 17;

        int actual = solution.beautySum(s);

        assertEquals(expected, actual);
    }
}
