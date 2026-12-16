package leetcode.arrays.lc_3039_apply_operations_to_make_string_empty.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3039_ApplyOperationsToMakeStringEmpty}.
 * Problem: Apply Operations to Make String Empty - https://leetcode.com/problems/apply-operations-to-make-string-empty/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3039_ApplyOperationsToMakeStringEmptyTest {

    private final Solution3039_ApplyOperationsToMakeStringEmpty solution = new Solution3039_ApplyOperationsToMakeStringEmpty();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabcbbca"
        // Output: "ba"
        String s = "aabcbbca";
        String expected = "ba";

        String actual = solution.lastNonEmptyString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd"
        // Output: "abcd"
        String s = "abcd";
        String expected = "abcd";

        String actual = solution.lastNonEmptyString(s);

        assertEquals(expected, actual);
    }
}
