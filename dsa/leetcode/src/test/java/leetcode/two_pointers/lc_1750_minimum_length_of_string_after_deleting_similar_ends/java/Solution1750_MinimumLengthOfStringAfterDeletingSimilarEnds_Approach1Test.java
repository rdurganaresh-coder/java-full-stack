package leetcode.two_pointers.lc_1750_minimum_length_of_string_after_deleting_similar_ends.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1}.
 * Problem: Minimum Length of String After Deleting Similar Ends - https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1Test {

    private final Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1 solution = new Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ca"
        // Output: 2
        String s = "ca";
        int expected = 2;

        int actual = solution.minimumLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cabaabac"
        // Output: 0
        String s = "cabaabac";
        int expected = 0;

        int actual = solution.minimumLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aabccabba"
        // Output: 3
        String s = "aabccabba";
        int expected = 3;

        int actual = solution.minimumLength(s);

        assertEquals(expected, actual);
    }
}
