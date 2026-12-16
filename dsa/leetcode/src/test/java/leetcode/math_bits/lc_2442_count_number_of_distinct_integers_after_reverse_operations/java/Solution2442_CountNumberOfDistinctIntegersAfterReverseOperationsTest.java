package leetcode.math_bits.lc_2442_count_number_of_distinct_integers_after_reverse_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations}.
 * Problem: Count Number of Distinct Integers After Reverse Operations - https://leetcode.com/problems/count-number-of-distinct-integers-after-reverse-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2442_CountNumberOfDistinctIntegersAfterReverseOperationsTest {

    private final Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations solution = new Solution2442_CountNumberOfDistinctIntegersAfterReverseOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,13,10,12,31]
        // Output: 6
        int[] nums = new int[]{1, 13, 10, 12, 31};
        int expected = 6;

        int actual = solution.countDistinctIntegers(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2]
        // Output: 1
        int[] nums = new int[]{2, 2, 2};
        int expected = 1;

        int actual = solution.countDistinctIntegers(nums);

        assertEquals(expected, actual);
    }
}
