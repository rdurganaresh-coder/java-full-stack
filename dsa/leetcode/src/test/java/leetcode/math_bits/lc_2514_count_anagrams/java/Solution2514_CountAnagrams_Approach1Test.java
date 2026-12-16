package leetcode.math_bits.lc_2514_count_anagrams.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2514_CountAnagrams_Approach1}.
 * Problem: Count Anagrams - https://leetcode.com/problems/count-anagrams/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2514_CountAnagrams_Approach1Test {

    private final Solution2514_CountAnagrams_Approach1 solution = new Solution2514_CountAnagrams_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "too hot"
        // Output: 18
        String s = "too hot";
        int expected = 18;

        int actual = solution.countAnagrams(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa"
        // Output: 1
        String s = "aa";
        int expected = 1;

        int actual = solution.countAnagrams(s);

        assertEquals(expected, actual);
    }
}
