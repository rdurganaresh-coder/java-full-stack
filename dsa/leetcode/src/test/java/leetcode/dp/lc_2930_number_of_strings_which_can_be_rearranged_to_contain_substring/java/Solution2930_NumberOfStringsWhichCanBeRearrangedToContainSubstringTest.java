package leetcode.dp.lc_2930_number_of_strings_which_can_be_rearranged_to_contain_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring}.
 * Problem: Number of Strings Which Can Be Rearranged to Contain Substring - https://leetcode.com/problems/number-of-strings-which-can-be-rearranged-to-contain-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstringTest {

    private final Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring solution = new Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 12
        int n = 4;
        int expected = 12;

        int actual = solution.stringCount(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 83943898
        int n = 10;
        int expected = 83943898;

        int actual = solution.stringCount(n);

        assertEquals(expected, actual);
    }
}
