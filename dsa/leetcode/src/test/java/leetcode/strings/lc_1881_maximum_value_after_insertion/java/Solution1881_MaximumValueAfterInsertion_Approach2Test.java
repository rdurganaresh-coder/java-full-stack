package leetcode.strings.lc_1881_maximum_value_after_insertion.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1881_MaximumValueAfterInsertion_Approach2}.
 * Problem: Maximum Value after Insertion - https://leetcode.com/problems/maximum-value-after-insertion/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1881_MaximumValueAfterInsertion_Approach2Test {

    private final Solution1881_MaximumValueAfterInsertion_Approach2 solution = new Solution1881_MaximumValueAfterInsertion_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = "99", x = 9
        // Output: "999"
        String n = "99";
        int x = 9;
        String expected = "999";

        String actual = solution.maxValue(n, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = "-13", x = 2
        // Output: "-123"
        String n = "-13";
        int x = 2;
        String expected = "-123";

        String actual = solution.maxValue(n, x);

        assertEquals(expected, actual);
    }
}
