package leetcode.math_bits.lc_2584_split_the_array_to_make_coprime_products.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2584_SplitTheArrayToMakeCoprimeProducts}.
 * Problem: Split the Array to Make Coprime Products - https://leetcode.com/problems/split-the-array-to-make-coprime-products/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2584_SplitTheArrayToMakeCoprimeProductsTest {

    private final Solution2584_SplitTheArrayToMakeCoprimeProducts solution = new Solution2584_SplitTheArrayToMakeCoprimeProducts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,7,8,15,3,5]
        // Output: 2
        int[] nums = new int[]{4, 7, 8, 15, 3, 5};
        int expected = 2;

        int actual = solution.findValidSplit(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,7,15,8,3,5]
        // Output: -1
        int[] nums = new int[]{4, 7, 15, 8, 3, 5};
        int expected = -1;

        int actual = solution.findValidSplit(nums);

        assertEquals(expected, actual);
    }
}
