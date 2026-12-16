package leetcode.strings.lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2}.
 * Problem: Change Minimum Characters to Satisfy One of Three Conditions - https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2Test {

    private final Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2 solution = new Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "aba", b = "caa"
        // Output: 2
        String first = "aba";
        String second = "caa";
        int expected = 2;

        int actual = solution.minCharacters(first, second);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "dabadd", b = "cda"
        // Output: 3
        String first = "dabadd";
        String second = "cda";
        int expected = 3;

        int actual = solution.minCharacters(first, second);

        assertEquals(expected, actual);
    }
}
