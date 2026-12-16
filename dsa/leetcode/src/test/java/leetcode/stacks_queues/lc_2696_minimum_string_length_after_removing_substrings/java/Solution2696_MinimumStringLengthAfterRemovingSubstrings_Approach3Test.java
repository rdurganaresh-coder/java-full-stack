package leetcode.stacks_queues.lc_2696_minimum_string_length_after_removing_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3}.
 * Problem: Minimum String Length After Removing Substrings - https://leetcode.com/problems/minimum-string-length-after-removing-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3Test {

    private final Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3 solution = new Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ABFCACDB"
        // Output: 2
        String s = "ABFCACDB";
        int expected = 2;

        int actual = solution.minLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ACBBD"
        // Output: 5
        String s = "ACBBD";
        int expected = 5;

        int actual = solution.minLength(s);

        assertEquals(expected, actual);
    }
}
