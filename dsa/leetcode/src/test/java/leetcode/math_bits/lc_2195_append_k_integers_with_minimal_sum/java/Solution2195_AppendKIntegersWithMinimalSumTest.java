package leetcode.math_bits.lc_2195_append_k_integers_with_minimal_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2195_AppendKIntegersWithMinimalSum}.
 * Problem: Append K Integers With Minimal Sum - https://leetcode.com/problems/append-k-integers-with-minimal-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2195_AppendKIntegersWithMinimalSumTest {

    private final Solution2195_AppendKIntegersWithMinimalSum solution = new Solution2195_AppendKIntegersWithMinimalSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,25,10,25], k = 2
        // Output: 5
        int[] nums = new int[]{1, 4, 25, 10, 25};
        int k = 2;
        long expected = 5L;

        long actual = solution.minimalKSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,6], k = 6
        // Output: 25
        int[] nums = new int[]{5, 6};
        int k = 6;
        long expected = 25L;

        long actual = solution.minimalKSum(nums, k);

        assertEquals(expected, actual);
    }
}
