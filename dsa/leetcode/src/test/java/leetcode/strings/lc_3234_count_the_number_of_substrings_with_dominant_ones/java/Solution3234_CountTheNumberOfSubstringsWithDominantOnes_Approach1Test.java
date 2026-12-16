package leetcode.strings.lc_3234_count_the_number_of_substrings_with_dominant_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1}.
 * Problem: Count the Number of Substrings With Dominant Ones - https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1Test {

    private final Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1 solution = new Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "00011"
        // Output: 5
        String s = "00011";
        int expected = 5;

        int actual = solution.numberOfSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "101101"
        // Output: 16
        String s = "101101";
        int expected = 16;

        int actual = solution.numberOfSubstrings(s);

        assertEquals(expected, actual);
    }
}
