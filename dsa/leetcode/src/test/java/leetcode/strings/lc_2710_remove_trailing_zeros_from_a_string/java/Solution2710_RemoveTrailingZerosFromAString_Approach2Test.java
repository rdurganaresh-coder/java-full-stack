package leetcode.strings.lc_2710_remove_trailing_zeros_from_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2710_RemoveTrailingZerosFromAString_Approach2}.
 * Problem: Remove Trailing Zeros From a String - https://leetcode.com/problems/remove-trailing-zeros-from-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2710_RemoveTrailingZerosFromAString_Approach2Test {

    private final Solution2710_RemoveTrailingZerosFromAString_Approach2 solution = new Solution2710_RemoveTrailingZerosFromAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "51230100"
        // Output: "512301"
        String num = "51230100";
        String expected = "512301";

        String actual = solution.removeTrailingZeros(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "123"
        // Output: "123"
        String num = "123";
        String expected = "123";

        String actual = solution.removeTrailingZeros(num);

        assertEquals(expected, actual);
    }
}
