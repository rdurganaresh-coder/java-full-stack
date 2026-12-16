package leetcode.strings.lc_2840_check_if_strings_can_be_made_equal_with_operations_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1}.
 * Problem: Check if Strings Can be Made Equal With Operations II - https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1Test {

    private final Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1 solution = new Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "abcdba", s2 = "cabdab"
        // Output: true
        String s1 = "abcdba";
        String s2 = "cabdab";
        boolean expected = true;

        boolean actual = solution.checkStrings(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "abe", s2 = "bea"
        // Output: false
        String s1 = "abe";
        String s2 = "bea";
        boolean expected = false;

        boolean actual = solution.checkStrings(s1, s2);

        assertEquals(expected, actual);
    }
}
