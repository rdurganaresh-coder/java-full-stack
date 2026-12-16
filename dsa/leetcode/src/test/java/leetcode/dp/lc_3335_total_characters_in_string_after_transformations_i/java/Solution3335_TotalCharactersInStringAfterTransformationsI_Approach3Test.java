package leetcode.dp.lc_3335_total_characters_in_string_after_transformations_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3}.
 * Problem: Total Characters in String After Transformations I - https://leetcode.com/problems/total-characters-in-string-after-transformations-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3Test {

    private final Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3 solution = new Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcyy", t = 2
        // Output: 7
        String s = "abcyy";
        int t = 2;
        int expected = 7;

        int actual = solution.lengthAfterTransformations(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "azbk", t = 1
        // Output: 5
        String s = "azbk";
        int t = 1;
        int expected = 5;

        int actual = solution.lengthAfterTransformations(s, t);

        assertEquals(expected, actual);
    }
}
