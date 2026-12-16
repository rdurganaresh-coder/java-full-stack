package leetcode.binary_search.lc_0888_fair_candy_swap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0888_FairCandySwap}.
 * Problem: Fair Candy Swap - https://leetcode.com/problems/fair-candy-swap/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0888_FairCandySwapTest {

    private final Solution0888_FairCandySwap solution = new Solution0888_FairCandySwap();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  aliceSizes = [1,1], bobSizes = [2,2]
        // Output: [1,2]
        int[] alice = new int[]{1, 1};
        int[] bob = new int[]{2, 2};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.fairCandySwap(alice, bob);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  aliceSizes = [1,2], bobSizes = [2,3]
        // Output: [1,2]
        int[] alice = new int[]{1, 2};
        int[] bob = new int[]{2, 3};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.fairCandySwap(alice, bob);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  aliceSizes = [2], bobSizes = [1,3]
        // Output: [2,3]
        int[] alice = new int[]{2};
        int[] bob = new int[]{1, 3};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.fairCandySwap(alice, bob);

        assertArrayEquals(expected, actual);
    }
}
