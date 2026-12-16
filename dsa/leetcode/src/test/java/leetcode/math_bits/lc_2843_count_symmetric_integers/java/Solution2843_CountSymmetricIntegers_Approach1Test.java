package leetcode.math_bits.lc_2843_count_symmetric_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2843_CountSymmetricIntegers_Approach1}.
 * Problem: Count Symmetric Integers - https://leetcode.com/problems/count-symmetric-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2843_CountSymmetricIntegers_Approach1Test {

    private final Solution2843_CountSymmetricIntegers_Approach1 solution = new Solution2843_CountSymmetricIntegers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = 1, high = 100
        // Output: 9
        int low = 1;
        int high = 100;
        int expected = 9;

        int actual = solution.countSymmetricIntegers(low, high);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = 1200, high = 1230
        // Output: 4
        int low = 1200;
        int high = 1230;
        int expected = 4;

        int actual = solution.countSymmetricIntegers(low, high);

        assertEquals(expected, actual);
    }
}
