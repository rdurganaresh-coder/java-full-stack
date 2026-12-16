package leetcode.arrays.lc_1726_tuple_with_same_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1726_TupleWithSameProduct_Approach2}.
 * Problem: Tuple with Same Product - https://leetcode.com/problems/tuple-with-same-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1726_TupleWithSameProduct_Approach2Test {

    private final Solution1726_TupleWithSameProduct_Approach2 solution = new Solution1726_TupleWithSameProduct_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,4,6]
        // Output: 8
        int[] nums = new int[]{2, 3, 4, 6};
        int expected = 8;

        int actual = solution.tupleSameProduct(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,5,10]
        // Output: 16
        int[] nums = new int[]{1, 2, 4, 5, 10};
        int expected = 16;

        int actual = solution.tupleSameProduct(nums);

        assertEquals(expected, actual);
    }
}
