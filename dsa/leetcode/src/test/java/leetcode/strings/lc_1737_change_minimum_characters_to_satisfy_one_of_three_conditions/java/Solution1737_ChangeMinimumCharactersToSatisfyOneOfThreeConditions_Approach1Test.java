package leetcode.strings.lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1}.
 * Problem: Change Minimum Characters to Satisfy One of Three Conditions - https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1Test {

    private final Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1 solution = new Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "aba", b = "caa"
        // Output: 2
        String a = "aba";
        String b = "caa";
        int expected = 2;

        int actual = solution.minCharacters(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "dabadd", b = "cda"
        // Output: 3
        String a = "dabadd";
        String b = "cda";
        int expected = 3;

        int actual = solution.minCharacters(a, b);

        assertEquals(expected, actual);
    }
}
