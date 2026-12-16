package leetcode.strings.lc_1374_generate_a_string_with_characters_that_have_odd_counts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1374_GenerateAStringWithCharactersThatHaveOddCounts}.
 * Problem: Generate a String With Characters That Have Odd Counts - https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1374_GenerateAStringWithCharactersThatHaveOddCountsTest {

    private final Solution1374_GenerateAStringWithCharactersThatHaveOddCounts solution = new Solution1374_GenerateAStringWithCharactersThatHaveOddCounts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: "pppz"
        int n = 4;
        String expected = "pppz";

        String actual = solution.generateTheString(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: "xy"
        int n = 2;
        String expected = "xy";

        String actual = solution.generateTheString(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 7
        // Output: "holasss"
        int n = 7;
        String expected = "holasss";

        String actual = solution.generateTheString(n);

        assertEquals(expected, actual);
    }
}
