package leetcode.math_bits.lc_1390_four_divisors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1390_FourDivisors_Approach1}.
 * Problem: Four Divisors - https://leetcode.com/problems/four-divisors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1390_FourDivisors_Approach1Test {

    private final Solution1390_FourDivisors_Approach1 solution = new Solution1390_FourDivisors_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [21,4,7]
        // Output: 32
        int[] nums = new int[]{21, 4, 7};
        int expected = 32;

        int actual = solution.sumFourDivisors(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [21,21]
        // Output: 64
        int[] nums = new int[]{21, 21};
        int expected = 64;

        int actual = solution.sumFourDivisors(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 0;

        int actual = solution.sumFourDivisors(nums);

        assertEquals(expected, actual);
    }
}
