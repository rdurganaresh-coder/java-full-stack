package leetcode.dp.lc_2262_total_appeal_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2262_TotalAppealOfAString_Approach2}.
 * Problem: Total Appeal of A String - https://leetcode.com/problems/total-appeal-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2262_TotalAppealOfAString_Approach2Test {

    private final Solution2262_TotalAppealOfAString_Approach2 solution = new Solution2262_TotalAppealOfAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abbca"
        // Output: 28
        String s = "abbca";
        long expected = 28L;

        long actual = solution.appealSum(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "code"
        // Output: 20
        String s = "code";
        long expected = 20L;

        long actual = solution.appealSum(s);

        assertEquals(expected, actual);
    }
}
