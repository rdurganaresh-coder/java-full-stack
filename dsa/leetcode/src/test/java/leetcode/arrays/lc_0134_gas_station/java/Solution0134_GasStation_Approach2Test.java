package leetcode.arrays.lc_0134_gas_station.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0134_GasStation_Approach2}.
 * Problem: Gas Station - https://leetcode.com/problems/gas-station/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0134_GasStation_Approach2Test {

    private final Solution0134_GasStation_Approach2 solution = new Solution0134_GasStation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  gas = [1,2,3,4,5], cost = [3,4,5,1,2]
        // Output: 3
        int[] gas = new int[]{1, 2, 3, 4, 5};
        int[] cost = new int[]{3, 4, 5, 1, 2};
        int expected = 3;

        int actual = solution.canCompleteCircuit(gas, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  gas = [2,3,4], cost = [3,4,3]
        // Output: -1
        int[] gas = new int[]{2, 3, 4};
        int[] cost = new int[]{3, 4, 3};
        int expected = -1;

        int actual = solution.canCompleteCircuit(gas, cost);

        assertEquals(expected, actual);
    }
}
