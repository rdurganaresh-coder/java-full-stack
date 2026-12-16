package leetcode.binary_search.lc_3145_find_products_of_elements_of_big_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3145_FindProductsOfElementsOfBigArray}.
 * Problem: Find Products of Elements of Big Array - https://leetcode.com/problems/find-products-of-elements-of-big-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3145_FindProductsOfElementsOfBigArrayTest {

    private final Solution3145_FindProductsOfElementsOfBigArray solution = new Solution3145_FindProductsOfElementsOfBigArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [[1,3,7]]
        // Output: [4]
        long[][] queries = new long[][]{{1L, 3L, 7L}};
        int[] expected = new int[]{4};

        int[] actual = solution.findProductsOfElements(queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [[2,5,3],[7,7,4]]
        // Output: [2,2]
        long[][] queries = new long[][]{{2L, 5L, 3L}, {7L, 7L, 4L}};
        int[] expected = new int[]{2, 2};

        int[] actual = solution.findProductsOfElements(queries);

        assertArrayEquals(expected, actual);
    }
}
