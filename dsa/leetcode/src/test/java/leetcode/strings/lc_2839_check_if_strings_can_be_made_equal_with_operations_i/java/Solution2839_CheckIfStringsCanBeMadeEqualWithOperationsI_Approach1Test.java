package leetcode.strings.lc_2839_check_if_strings_can_be_made_equal_with_operations_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1}.
 * Problem: Check if Strings Can be Made Equal With Operations I - https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1Test {

    private final Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1 solution = new Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "abcd", s2 = "cdab"
        // Output: true
        String s1 = "abcd";
        String s2 = "cdab";
        boolean expected = true;

        boolean actual = solution.canBeEqual(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "abcd", s2 = "dacb"
        // Output: false
        String s1 = "abcd";
        String s2 = "dacb";
        boolean expected = false;

        boolean actual = solution.canBeEqual(s1, s2);

        assertEquals(expected, actual);
    }
}
