package leetcode.two_pointers.lc_3258_count_substrings_that_satisfy_k_constraint_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3258_CountSubstringsThatSatisfyKConstraintI}.
 * Problem: Count Substrings That Satisfy K-Constraint I - https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3258_CountSubstringsThatSatisfyKConstraintITest {

    private final Solution3258_CountSubstringsThatSatisfyKConstraintI solution = new Solution3258_CountSubstringsThatSatisfyKConstraintI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "10101", k = 1
        // Output: 12
        String s = "10101";
        int k = 1;
        int expected = 12;

        int actual = solution.countKConstraintSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1010101", k = 2
        // Output: 25
        String s = "1010101";
        int k = 2;
        int expected = 25;

        int actual = solution.countKConstraintSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "11111", k = 1
        // Output: 15
        String s = "11111";
        int k = 1;
        int expected = 15;

        int actual = solution.countKConstraintSubstrings(s, k);

        assertEquals(expected, actual);
    }
}
