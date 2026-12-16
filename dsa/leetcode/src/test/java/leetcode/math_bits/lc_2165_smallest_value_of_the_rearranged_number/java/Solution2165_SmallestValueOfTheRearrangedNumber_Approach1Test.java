package leetcode.math_bits.lc_2165_smallest_value_of_the_rearranged_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2165_SmallestValueOfTheRearrangedNumber_Approach1}.
 * Problem: Smallest Value of the Rearranged Number - https://leetcode.com/problems/smallest-value-of-the-rearranged-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2165_SmallestValueOfTheRearrangedNumber_Approach1Test {

    private final Solution2165_SmallestValueOfTheRearrangedNumber_Approach1 solution = new Solution2165_SmallestValueOfTheRearrangedNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 310
        // Output: 103
        long num = 310L;
        long expected = 103L;

        long actual = solution.smallestNumber(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = -7605
        // Output: -7650
        long num = -7605L;
        long expected = -7650L;

        long actual = solution.smallestNumber(num);

        assertEquals(expected, actual);
    }
}
