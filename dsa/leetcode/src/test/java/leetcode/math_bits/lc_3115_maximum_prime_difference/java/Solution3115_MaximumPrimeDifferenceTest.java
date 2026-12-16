package leetcode.math_bits.lc_3115_maximum_prime_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3115_MaximumPrimeDifference}.
 * Problem: Maximum Prime Difference - https://leetcode.com/problems/maximum-prime-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3115_MaximumPrimeDifferenceTest {

    private final Solution3115_MaximumPrimeDifference solution = new Solution3115_MaximumPrimeDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,9,5,3]
        // Output: 3
        int[] nums = new int[]{4, 2, 9, 5, 3};
        int expected = 3;

        int actual = solution.maximumPrimeDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,8,2,8]
        // Output: 0
        int[] nums = new int[]{4, 8, 2, 8};
        int expected = 0;

        int actual = solution.maximumPrimeDifference(nums);

        assertEquals(expected, actual);
    }
}
