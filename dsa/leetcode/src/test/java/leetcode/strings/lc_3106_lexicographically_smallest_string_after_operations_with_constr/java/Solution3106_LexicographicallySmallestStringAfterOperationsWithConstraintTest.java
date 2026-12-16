package leetcode.strings.lc_3106_lexicographically_smallest_string_after_operations_with_constr.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3106_LexicographicallySmallestStringAfterOperationsWithConstraint}.
 * Problem: Lexicographically Smallest String After Operations With Constraint - https://leetcode.com/problems/lexicographically-smallest-string-after-operations-with-constraint/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3106_LexicographicallySmallestStringAfterOperationsWithConstraintTest {

    private final Solution3106_LexicographicallySmallestStringAfterOperationsWithConstraint solution = new Solution3106_LexicographicallySmallestStringAfterOperationsWithConstraint();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "zbbz", k = 3
        // Output: "aaaz"
        String s = "zbbz";
        int k = 3;
        String expected = "aaaz";

        String actual = solution.getSmallestString(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "xaxcd", k = 4
        // Output: "aawcd"
        String s = "xaxcd";
        int k = 4;
        String expected = "aawcd";

        String actual = solution.getSmallestString(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "lol", k = 0
        // Output: "lol"
        String s = "lol";
        int k = 0;
        String expected = "lol";

        String actual = solution.getSmallestString(s, k);

        assertEquals(expected, actual);
    }
}
