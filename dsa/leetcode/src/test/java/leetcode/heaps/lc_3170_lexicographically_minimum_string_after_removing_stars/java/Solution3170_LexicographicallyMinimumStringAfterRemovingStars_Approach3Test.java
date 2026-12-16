package leetcode.heaps.lc_3170_lexicographically_minimum_string_after_removing_stars.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3}.
 * Problem: Lexicographically Minimum String After Removing Stars - https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3Test {

    private final Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3 solution = new Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaba*"
        // Output: "aab"
        String s = "aaba*";
        String expected = "aab";

        String actual = solution.clearStars(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc"
        // Output: "abc"
        String s = "abc";
        String expected = "abc";

        String actual = solution.clearStars(s);

        assertEquals(expected, actual);
    }
}
