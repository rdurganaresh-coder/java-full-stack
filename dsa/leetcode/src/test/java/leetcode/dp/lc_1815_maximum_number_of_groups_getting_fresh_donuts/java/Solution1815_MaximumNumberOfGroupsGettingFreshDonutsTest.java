package leetcode.dp.lc_1815_maximum_number_of_groups_getting_fresh_donuts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1815_MaximumNumberOfGroupsGettingFreshDonuts}.
 * Problem: Maximum Number of Groups Getting Fresh Donuts - https://leetcode.com/problems/maximum-number-of-groups-getting-fresh-donuts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1815_MaximumNumberOfGroupsGettingFreshDonutsTest {

    private final Solution1815_MaximumNumberOfGroupsGettingFreshDonuts solution = new Solution1815_MaximumNumberOfGroupsGettingFreshDonuts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  batchSize = 3, groups = [1,2,3,4,5,6]
        // Output: 4
        int batchSize = 3;
        int[] groups = new int[]{1, 2, 3, 4, 5, 6};
        int expected = 4;

        int actual = solution.maxHappyGroups(batchSize, groups);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  batchSize = 4, groups = [1,3,2,5,2,2,1,6]
        // Output: 4
        int batchSize = 4;
        int[] groups = new int[]{1, 3, 2, 5, 2, 2, 1, 6};
        int expected = 4;

        int actual = solution.maxHappyGroups(batchSize, groups);

        assertEquals(expected, actual);
    }
}
