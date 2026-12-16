package leetcode.math_bits.lc_3492_maximum_containers_on_a_ship.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3492_MaximumContainersOnAShip_Approach2}.
 * Problem: Maximum Containers on a Ship - https://leetcode.com/problems/maximum-containers-on-a-ship/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3492_MaximumContainersOnAShip_Approach2Test {

    private final Solution3492_MaximumContainersOnAShip_Approach2 solution = new Solution3492_MaximumContainersOnAShip_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, w = 3, maxWeight = 15
        // Output: 4
        int n = 2;
        int w = 3;
        int maxWeight = 15;
        int expected = 4;

        int actual = solution.maxContainers(n, w, maxWeight);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, w = 5, maxWeight = 20
        // Output: 4
        int n = 3;
        int w = 5;
        int maxWeight = 20;
        int expected = 4;

        int actual = solution.maxContainers(n, w, maxWeight);

        assertEquals(expected, actual);
    }
}
