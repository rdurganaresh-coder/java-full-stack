package leetcode.strings.lc_1625_lexicographically_smallest_string_after_applying_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1}.
 * Problem: Lexicographically Smallest String After Applying Operations - https://leetcode.com/problems/lexicographically-smallest-string-after-applying-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1Test {

    private final Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1 solution = new Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "5525", a = 9, b = 2
        // Output: "2050"
        String s = "5525";
        int a = 9;
        int b = 2;
        String expected = "2050";

        String actual = solution.findLexSmallestString(s, a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "74", a = 5, b = 1
        // Output: "24"
        String s = "74";
        int a = 5;
        int b = 1;
        String expected = "24";

        String actual = solution.findLexSmallestString(s, a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0011", a = 4, b = 2
        // Output: "0011"
        String s = "0011";
        int a = 4;
        int b = 2;
        String expected = "0011";

        String actual = solution.findLexSmallestString(s, a, b);

        assertEquals(expected, actual);
    }
}
