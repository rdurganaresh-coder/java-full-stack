package leetcode.arrays.lc_0547_number_of_provinces.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0547_NumberOfProvinces_Approach3}.
 * Problem: Number of Provinces - https://leetcode.com/problems/number-of-provinces/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0547_NumberOfProvinces_Approach3Test {

    private final Solution0547_NumberOfProvinces_Approach3 solution = new Solution0547_NumberOfProvinces_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  isConnected = [[1,1,0],[1,1,0],[0,0,1]]
        // Output: 2
        int[][] isConnected = new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        int expected = 2;

        int actual = solution.findCircleNum(isConnected);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  isConnected = [[1,0,0],[0,1,0],[0,0,1]]
        // Output: 3
        int[][] isConnected = new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int expected = 3;

        int actual = solution.findCircleNum(isConnected);

        assertEquals(expected, actual);
    }
}
