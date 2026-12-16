package leetcode.arrays.lc_2960_count_tested_devices_after_test_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2960_CountTestedDevicesAfterTestOperations}.
 * Problem: Count Tested Devices After Test Operations - https://leetcode.com/problems/count-tested-devices-after-test-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2960_CountTestedDevicesAfterTestOperationsTest {

    private final Solution2960_CountTestedDevicesAfterTestOperations solution = new Solution2960_CountTestedDevicesAfterTestOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  batteryPercentages = [1,1,2,1,3]
        // Output: 3
        int[] batteryPercentages = new int[]{1, 1, 2, 1, 3};
        int expected = 3;

        int actual = solution.countTestedDevices(batteryPercentages);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  batteryPercentages = [0,1,2]
        // Output: 2
        int[] batteryPercentages = new int[]{0, 1, 2};
        int expected = 2;

        int actual = solution.countTestedDevices(batteryPercentages);

        assertEquals(expected, actual);
    }
}
