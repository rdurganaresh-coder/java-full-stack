package leetcode.math_bits.lc_3272_find_the_count_of_good_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3272_FindTheCountOfGoodIntegers_Approach1}.
 * Problem: Find the Count of Good Integers - https://leetcode.com/problems/find-the-count-of-good-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3272_FindTheCountOfGoodIntegers_Approach1Test {

    private final Solution3272_FindTheCountOfGoodIntegers_Approach1 solution = new Solution3272_FindTheCountOfGoodIntegers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 5
        // Output: 27
        int n = 3;
        int k = 5;
        long expected = 27L;

        long actual = solution.countGoodIntegers(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 4
        // Output: 2
        int n = 1;
        int k = 4;
        long expected = 2L;

        long actual = solution.countGoodIntegers(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, k = 6
        // Output: 2468
        int n = 5;
        int k = 6;
        long expected = 2468L;

        long actual = solution.countGoodIntegers(n, k);

        assertEquals(expected, actual);
    }
}
