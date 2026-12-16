package leetcode.binary_search.lc_2064_minimized_maximum_of_products_distributed_to_any_store.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1}.
 * Problem: Minimized Maximum of Products Distributed to Any Store - https://leetcode.com/problems/minimized-maximum-of-products-distributed-to-any-store/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1Test {

    private final Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1 solution = new Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, quantities = [11,6]
        // Output: 3
        int n = 6;
        int[] quantities = new int[]{11, 6};
        int expected = 3;

        int actual = solution.minimizedMaximum(n, quantities);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, quantities = [15,10,10]
        // Output: 5
        int n = 7;
        int[] quantities = new int[]{15, 10, 10};
        int expected = 5;

        int actual = solution.minimizedMaximum(n, quantities);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1, quantities = [100000]
        // Output: 100000
        int n = 1;
        int[] quantities = new int[]{100000};
        int expected = 100000;

        int actual = solution.minimizedMaximum(n, quantities);

        assertEquals(expected, actual);
    }
}
