package leetcode.dp.lc_3539_find_sum_of_array_product_of_magical_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1}.
 * Problem: Find Sum of Array Product of Magical Sequences - https://leetcode.com/problems/find-sum-of-array-product-of-magical-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1Test {

    private final Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1 solution = new Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 5, k = 5, nums = [1,10,100,10000,1000000]
        // Output: 991600007
        int m = 5;
        int k = 5;
        int[] nums = new int[]{1, 10, 100, 10000, 1000000};
        int expected = 991600007;

        int actual = solution.magicalSum(m, k, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 2, k = 2, nums = [5,4,3,2,1]
        // Output: 170
        int m = 2;
        int k = 2;
        int[] nums = new int[]{5, 4, 3, 2, 1};
        int expected = 170;

        int actual = solution.magicalSum(m, k, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  m = 1, k = 1, nums = [28]
        // Output: 28
        int m = 1;
        int k = 1;
        int[] nums = new int[]{28};
        int expected = 28;

        int actual = solution.magicalSum(m, k, nums);

        assertEquals(expected, actual);
    }
}
