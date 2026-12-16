package leetcode.binary_search.lc_2601_prime_subtraction_operation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2601_PrimeSubtractionOperation_Approach1}.
 * Problem: Prime Subtraction Operation - https://leetcode.com/problems/prime-subtraction-operation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2601_PrimeSubtractionOperation_Approach1Test {

    private final Solution2601_PrimeSubtractionOperation_Approach1 solution = new Solution2601_PrimeSubtractionOperation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,9,6,10]
        // Output: true
        int[] nums = new int[]{4, 9, 6, 10};
        boolean expected = true;

        boolean actual = solution.primeSubOperation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,8,11,12]
        // Output: true
        int[] nums = new int[]{6, 8, 11, 12};
        boolean expected = true;

        boolean actual = solution.primeSubOperation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,8,3]
        // Output: false
        int[] nums = new int[]{5, 8, 3};
        boolean expected = false;

        boolean actual = solution.primeSubOperation(nums);

        assertEquals(expected, actual);
    }
}
