package leetcode.math_bits.lc_2521_distinct_prime_factors_of_product_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2521_DistinctPrimeFactorsOfProductOfArray}.
 * Problem: Distinct Prime Factors of Product of Array - https://leetcode.com/problems/distinct-prime-factors-of-product-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2521_DistinctPrimeFactorsOfProductOfArrayTest {

    private final Solution2521_DistinctPrimeFactorsOfProductOfArray solution = new Solution2521_DistinctPrimeFactorsOfProductOfArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,3,7,10,6]
        // Output: 4
        int[] nums = new int[]{2, 4, 3, 7, 10, 6};
        int expected = 4;

        int actual = solution.distinctPrimeFactors(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,8,16]
        // Output: 1
        int[] nums = new int[]{2, 4, 8, 16};
        int expected = 1;

        int actual = solution.distinctPrimeFactors(nums);

        assertEquals(expected, actual);
    }
}
