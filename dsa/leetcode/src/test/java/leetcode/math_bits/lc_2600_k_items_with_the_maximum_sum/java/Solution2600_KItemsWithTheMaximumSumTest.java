package leetcode.math_bits.lc_2600_k_items_with_the_maximum_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2600_KItemsWithTheMaximumSum}.
 * Problem: K Items With the Maximum Sum - https://leetcode.com/problems/k-items-with-the-maximum-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2600_KItemsWithTheMaximumSumTest {

    private final Solution2600_KItemsWithTheMaximumSum solution = new Solution2600_KItemsWithTheMaximumSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numOnes = 3, numZeros = 2, numNegOnes = 0, k = 2
        // Output: 2
        int numOnes = 3;
        int numZeros = 2;
        int numNegOnes = 0;
        int k = 2;
        int expected = 2;

        int actual = solution.kItemsWithMaximumSum(numOnes, numZeros, numNegOnes, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numOnes = 3, numZeros = 2, numNegOnes = 0, k = 4
        // Output: 3
        int numOnes = 3;
        int numZeros = 2;
        int numNegOnes = 0;
        int k = 4;
        int expected = 3;

        int actual = solution.kItemsWithMaximumSum(numOnes, numZeros, numNegOnes, k);

        assertEquals(expected, actual);
    }
}
