package leetcode.arrays.lc_0517_super_washing_machines.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0517_SuperWashingMachines_Approach1}.
 * Problem: Super Washing Machines - https://leetcode.com/problems/super-washing-machines/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0517_SuperWashingMachines_Approach1Test {

    private final Solution0517_SuperWashingMachines_Approach1 solution = new Solution0517_SuperWashingMachines_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  machines = [1,0,5]
        // Output: 3
        int[] machines = new int[]{1, 0, 5};
        int expected = 3;

        int actual = solution.findMinMoves(machines);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  machines = [0,3,0]
        // Output: 2
        int[] machines = new int[]{0, 3, 0};
        int expected = 2;

        int actual = solution.findMinMoves(machines);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  machines = [0,2,0]
        // Output: -1
        int[] machines = new int[]{0, 2, 0};
        int expected = -1;

        int actual = solution.findMinMoves(machines);

        assertEquals(expected, actual);
    }
}
