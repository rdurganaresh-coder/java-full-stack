package leetcode.binary_search.lc_0793_preimage_size_of_factorial_zeroes_function.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2}.
 * Problem: Preimage Size of Factorial Zeroes Function - https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2Test {

    private final Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2 solution = new Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 0
        // Output: 5
        int k = 0;
        int expected = 5;

        int actual = solution.preimageSizeFZF(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 5
        // Output: 0
        int k = 5;
        int expected = 0;

        int actual = solution.preimageSizeFZF(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 3
        // Output: 5
        int k = 3;
        int expected = 5;

        int actual = solution.preimageSizeFZF(k);

        assertEquals(expected, actual);
    }
}
