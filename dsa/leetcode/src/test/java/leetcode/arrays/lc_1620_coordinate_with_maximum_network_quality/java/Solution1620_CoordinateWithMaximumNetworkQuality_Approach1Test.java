package leetcode.arrays.lc_1620_coordinate_with_maximum_network_quality.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1620_CoordinateWithMaximumNetworkQuality_Approach1}.
 * Problem: Coordinate With Maximum Network Quality - https://leetcode.com/problems/coordinate-with-maximum-network-quality/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1620_CoordinateWithMaximumNetworkQuality_Approach1Test {

    private final Solution1620_CoordinateWithMaximumNetworkQuality_Approach1 solution = new Solution1620_CoordinateWithMaximumNetworkQuality_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  towers = [[1,2,5],[2,1,7],[3,1,9]], radius = 2
        // Output: [2,1]
        int[][] towers = new int[][]{{1, 2, 5}, {2, 1, 7}, {3, 1, 9}};
        int radius = 2;
        int[] expected = new int[]{2, 1};

        int[] actual = solution.bestCoordinate(towers, radius);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  towers = [[23,11,21]], radius = 9
        // Output: [23,11]
        int[][] towers = new int[][]{{23, 11, 21}};
        int radius = 9;
        int[] expected = new int[]{23, 11};

        int[] actual = solution.bestCoordinate(towers, radius);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  towers = [[1,2,13],[2,1,7],[0,1,9]], radius = 2
        // Output: [1,2]
        int[][] towers = new int[][]{{1, 2, 13}, {2, 1, 7}, {0, 1, 9}};
        int radius = 2;
        int[] expected = new int[]{1, 2};

        int[] actual = solution.bestCoordinate(towers, radius);

        assertArrayEquals(expected, actual);
    }
}
