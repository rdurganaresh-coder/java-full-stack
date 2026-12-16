package leetcode.math_bits.lc_0667_beautiful_arrangement_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0667_BeautifulArrangementIi_Approach2}.
 * Problem: Beautiful Arrangement II - https://leetcode.com/problems/beautiful-arrangement-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0667_BeautifulArrangementIi_Approach2Test {

    private final Solution0667_BeautifulArrangementIi_Approach2 solution = new Solution0667_BeautifulArrangementIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 1
        // Output: [1,2,3]
        int n = 3;
        int k = 1;
        int[] expected = new int[]{1, 2, 3};

        int[] actual = solution.constructArray(n, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2
        // Output: [1,3,2]
        int n = 3;
        int k = 2;
        int[] expected = new int[]{1, 3, 2};

        int[] actual = solution.constructArray(n, k);

        assertArrayEquals(expected, actual);
    }
}
