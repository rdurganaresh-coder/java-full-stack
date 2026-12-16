package leetcode.strings.lc_1805_number_of_different_integers_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1805_NumberOfDifferentIntegersInAString}.
 * Problem: Number of Different Integers in a String - https://leetcode.com/problems/number-of-different-integers-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1805_NumberOfDifferentIntegersInAStringTest {

    private final Solution1805_NumberOfDifferentIntegersInAString solution = new Solution1805_NumberOfDifferentIntegersInAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "a123bc34d8ef34"
        // Output: 3
        String word = "a123bc34d8ef34";
        int expected = 3;

        int actual = solution.numDifferentIntegers(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "leet1234code234"
        // Output: 2
        String word = "leet1234code234";
        int expected = 2;

        int actual = solution.numDifferentIntegers(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "a1b01c001"
        // Output: 1
        String word = "a1b01c001";
        int expected = 1;

        int actual = solution.numDifferentIntegers(word);

        assertEquals(expected, actual);
    }
}
