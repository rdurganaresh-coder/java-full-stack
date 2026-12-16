package leetcode.arrays.lc_1710_maximum_units_on_a_truck.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1710_MaximumUnitsOnATruck}.
 * Problem: Maximum Units on a Truck - https://leetcode.com/problems/maximum-units-on-a-truck/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1710_MaximumUnitsOnATruckTest {

    private final Solution1710_MaximumUnitsOnATruck solution = new Solution1710_MaximumUnitsOnATruck();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  boxTypes = [[1,3],[2,2],[3,1]], truckSize = 4
        // Output: 8
        int[][] boxTypes = new int[][]{{1, 3}, {2, 2}, {3, 1}};
        int truckSize = 4;
        int expected = 8;

        int actual = solution.maximumUnits(boxTypes, truckSize);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  boxTypes = [[5,10],[2,5],[4,7],[3,9]], truckSize = 10
        // Output: 91
        int[][] boxTypes = new int[][]{{5, 10}, {2, 5}, {4, 7}, {3, 9}};
        int truckSize = 10;
        int expected = 91;

        int actual = solution.maximumUnits(boxTypes, truckSize);

        assertEquals(expected, actual);
    }
}
